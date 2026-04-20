package com.karthik.newsportal.core.schedulers;

import org.apache.sling.commons.scheduler.Scheduler;
import org.apache.sling.commons.scheduler.ScheduleOptions;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Deactivate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service = Runnable.class, immediate = true)
public class SimpleScheduler implements Runnable {

    private static final Logger log = LoggerFactory.getLogger(SimpleScheduler.class);

    @Reference
    private Scheduler scheduler;
    private static final String JOB_NAME = "Simple Sling Scheduler";

    @Activate
    protected void activate() {

        ScheduleOptions options = scheduler.EXPR("0 0/5 * * * ?"); 
        options.name(JOB_NAME);
        options.canRunConcurrently(false);

        scheduler.schedule(this, options);
        log.info("Scheduler Started");
    }

    @Deactivate
    protected void deactivate() {
        scheduler.unschedule(JOB_NAME);
        log.info("Scheduler Stopped"); 
    }

    @Override
    public void run() {
        log.info("Scheduler running at {}", new java.util.Date());
    }
}