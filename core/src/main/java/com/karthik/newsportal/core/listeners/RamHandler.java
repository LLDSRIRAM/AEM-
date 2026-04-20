package com.karthik.newsportal.core.listeners;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.event.EventHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.osgi.service.event.EventConstants;
import org.osgi.service.event.Event;
import com.day.cq.replication.ReplicationAction;

@Component(service = EventHandler.class,
           property= {EventConstants.EVENT_TOPIC+"="+ReplicationAction.EVENT_TOPIC,
           EventConstants.EVENT_FILTER + "(&(type = Activate) (path=/content/newsportal/us/en/jan/* ))"
})

public class RamHandler implements EventHandler{
    private static final Logger  log = LoggerFactory.getLogger(EventHandler.class);

    @Override
    public void handleEvent(Event event) {
        log.info("Sriram article handler");
        
        String[] properties = event.getPropertyNames();
        for(String property : properties ){
            log.info("PropertiesNames-{}, property value-{}", property,event.getProperty(property));;
        }
        
    }
}
