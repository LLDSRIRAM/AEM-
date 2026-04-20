package com.karthik.newsportal.core.sriram;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Modified;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(immediate = true, service = Sriram.class)
public class Sriram {
	private static final Logger log = LoggerFactory.getLogger(Sriram.class);
	
	@Activate
	public void activate() {
		log.info("Gopi is Activate .......!!!!");	
	}
	
	@Deactivate
	public void deActivate() {
		
		log.info("Gopi is DeActivate .......!!!!");
	}
	
	@Modified
	public void modify() {
		log.info("Sairam is Modified .......!!!!");
	}
	
}

