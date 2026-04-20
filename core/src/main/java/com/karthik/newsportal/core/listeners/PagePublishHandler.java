package com.karthik.newsportal.core.listeners;


import com.day.cq.replication.ReplicationAction;
import com.day.cq.replication.ReplicationActionType;
import org.apache.sling.api.resource.*;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.event.Event;
import org.osgi.service.event.EventHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

@Component(
    service = EventHandler.class,
    property = {"event.topics=com/day/cq/replication"},
     immediate = true
)
public class PagePublishHandler implements EventHandler {

    private static final Logger log = LoggerFactory.getLogger(PagePublishHandler.class);
    private static final String SUBSERVICE = "pagePublishServiceUser";

    @Reference
    private ResourceResolverFactory resolverFactory;

    @Override
    public void handleEvent(Event event) {
        ReplicationAction action = ReplicationAction.fromEvent(event);
        if (action == null || action.getType() != ReplicationActionType.ACTIVATE) {
            return;
        }

        String path = action.getPath();
        if (path == null) return;

        log.info("Page published: {}", path);
        updateChangedFlag(path);
    }

    private void updateChangedFlag(String path) {
        Map<String, Object> auth = new HashMap<>();
        auth.put(ResourceResolverFactory.SUBSERVICE, SUBSERVICE);

        try (ResourceResolver resolver = resolverFactory.getServiceResourceResolver(auth)) {
            Resource jcrContent = resolver.getResource(path + "/jcr:content");
            if (jcrContent != null) {
                ModifiableValueMap map = jcrContent.adaptTo(ModifiableValueMap.class);
                if (map != null && !Boolean.TRUE.equals(map.get("changed", Boolean.class))) {
                    map.put("changed", true);
                    resolver.commit();
                    log.info("Set jcr:content.changed=true for {}", path);
                }
            }
        } catch (LoginException | PersistenceException e) {
            log.error("Failed to update jcr:content.changed for {}", path, e);
        }
    }
}