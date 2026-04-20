/*package com.karthik.newsportal.core.schedulers;

import org.apache.sling.commons.scheduler.ScheduleOptions;
import org.apache.sling.commons.scheduler.Scheduler;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

@Component(service = Runnable.class, immediate = true)
public class SlingScheduler implements Runnable{


    private static final Logger log = LoggerFactory.getLogger(SlingScheduler.class);

    @Reference
    private Scheduler scheduler;
    private static final String JOB_NAME = "Simple Sling Scheduler";

    @Activate
    public void activate(){
        ScheduleOptions options = scheduler.EXPR("0 0/2 * * * ?");
        options.name(JOB_NAME);
        options.canRunConcurrently(false);

        scheduler.schedule(this, options);
        log.info("Scheduler Running");
    
    }
    @Deactivate
    public void deactivate(){
        scheduler.unschedule(JOB_NAME);
        log.info("Scheduler is Stopper");
    }
    @Override
    public void run(){
        log.info("Scheduler is running at{}", new java.util.Date());
    }

}
*/
