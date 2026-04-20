/*
 */
package com.karthik.newsportal.core.schedulers;

import com.day.cq.replication.ReplicationActionType;
import com.day.cq.replication.ReplicationException;
import com.day.cq.wcm.api.Page;
import com.day.cq.wcm.api.PageManager;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ResourceResolverFactory;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.Designate;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

/**
 * Scheduler that publishes pages under a configured path based on a cron
 * expression.
 * 
 * Note: AEM's Sling Scheduler automatically picks up Runnable components
 * and schedules them based on the scheduler_expression configuration property.
 */
@Designate(ocd = PagePublishScheduler.Config.class)
@Component(
    service = Runnable.class,
    property = {
        "scheduler.expression=0 */5 * * * ?",
        "scheduler.concurrent:Boolean=false"
    }
)
public class PagePublishScheduler implements Runnable {

    @ObjectClassDefinition(name = "NewsPortal Page Publish Scheduler", description = "Publishes all pages under a configured page path on a cron schedule")
    public @interface Config {

        @AttributeDefinition(name = "Scheduler expression", description = "Cron expression to control when the scheduler runs (e.g., 0 0 2 * * ? for daily at 2 AM)")
        String scheduler_expression() default "0 */3 * * * ?";

        @AttributeDefinition(name = "Scheduler concurrent", description = "Whether or not to schedule this task concurrently")
        boolean scheduler_concurrent() default false;

        @AttributeDefinition(name = "Page Path", description = "The root page path under which all pages will be published (e.g., /content/newsportal)")
        String pagePath() default "/content/newsportal";
    }

    private static final Logger log = LoggerFactory.getLogger(PagePublishScheduler.class);

    @Reference
    private ResourceResolverFactory resourceResolverFactory;

    @Reference
    private com.day.cq.replication.Replicator replicator;

    private String pagePath;

    @Override
    public void run() {
        log.info("========================================");
        log.info("Starting Page Publish Scheduler execution for path: {}", pagePath);
        log.info("========================================");

        ResourceResolver resolver = null;
        try {
            Map<String, Object> param = new HashMap<>();
            param.put(ResourceResolverFactory.SUBSERVICE, "pagePublishServiceUser");

            resolver = resourceResolverFactory.getServiceResourceResolver(param);
            if (resolver == null) {
                log.error("Could not obtain ResourceResolver with subservice 'pagePublishServiceUser'");
                log.error("Please ensure the system user 'pagePublishServiceUser' is properly configured");
                return;
            }

            Resource resource = resolver.getResource(pagePath);

            if (resource == null) {
                log.error("Resource not found at path: {}", pagePath);
                return;
            }

            log.info("Found resource at path: {}", pagePath);

            PageManager pageManager = resolver.adaptTo(PageManager.class);
            if (pageManager == null) {
                log.error("Could not adapt to PageManager");
                return;
            }

            Page rootPage = resource.adaptTo(Page.class);
            int publishedCount = 0;

            if (rootPage != null) {
                log.info("Root page found: {}", rootPage.getPath());
                publishPage(rootPage, resolver);
                publishedCount++;
            } else {
                log.warn("Resource at {} is not a page, skipping root page publication", pagePath);
            }

            // Iterate through all child pages
            publishedCount = publishChildPages(resource, resolver, publishedCount);

            log.info("========================================");
            log.info("Page Publish Scheduler execution completed. Total pages published: {}", publishedCount);
            log.info("========================================");

        } catch (Exception e) {
            log.error("Error while publishing pages under path: {}", pagePath, e);
        } finally {
            if (resolver != null && resolver.isLive()) {
                resolver.close();
            }
        }
    }

    /**
     * Publishes a single page to the publish instance
     */
    private void publishPage(Page page, ResourceResolver resolver) {
        try {
            log.info("Attempting to publish page: {} [{}]", page.getTitle(), page.getPath());

            // Get JCR Session for replication
            javax.jcr.Session session = resolver.adaptTo(javax.jcr.Session.class);
            if (session == null) {
                log.error("Could not obtain JCR Session from ResourceResolver");
                return;
            }

            // Activate the page using Replicator
            if (replicator != null) {
                replicator.replicate(session, ReplicationActionType.ACTIVATE, page.getPath());
                log.info("Successfully published page: {}", page.getPath());
            } else {
                log.error("Replicator service not available, cannot publish page: {}", page.getPath());
            }
        } catch (ReplicationException e) {
            log.error("Failed to publish page: {} - Error: {}", page.getPath(), e.getMessage());
        } catch (Exception e) {
            log.error("Unexpected error publishing page: {} - Error: {}", page.getPath(), e.getMessage(), e);
        }
    }

    /**
     * Recursively publishes all child pages under a resource
     */
    private int publishChildPages(Resource parentResource, ResourceResolver resolver, int count) {
        for (Resource child : parentResource.getChildren()) {
            Page childPage = child.adaptTo(Page.class);
            if (childPage != null) {
                log.debug("Found child page: {}", child.getPath());
                publishPage(childPage, resolver);
                count++;
            }
            // Recursively process children
            count = publishChildPages(child, resolver, count);
        }
        return count;
    }

    @Activate
    protected void activate(final Config config) {
        pagePath = config.pagePath();

        log.info("========================================");
        log.info("Page Publish Scheduler ACTIVATED");
        log.info("Page Path: {}", pagePath);
        log.info("Cron Expression: {}", config.scheduler_expression());
        log.info("Concurrent: {}", config.scheduler_concurrent());
        log.info("The scheduler will run automatically based on the cron expression");
        log.info("========================================");
    }

    @Deactivate
    protected void deactivate() {
        log.info("Page Publish Scheduler DEACTIVATED");
    }
}