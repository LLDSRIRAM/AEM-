/**  package com.karthik.newsportal.core.ServicesImp;

import java.util.HashMap;
import java.util.Map;

import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ResourceResolverFactory;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

@Component(service = SriramRes.class)
public class SriramRes {
    @Reference

----------- //   It is used for dependency injection of OSGi services.

----------- //    AEM uses OSGi framework, so services are injected using @Reference.

	ResourceResolverFactory factory;
	
	public ResourceResolver getResourceResolver() {
		ResourceResolver resolver = null;
		
		try {
			
			Map<String,Object> prop = new HashMap();
			prop.put(ResourceResolverFactory.SUBSERVICE, "eHandler");
			resolver = factory.getServiceResourceResolver(prop);
		}
		catch(org.apache.sling.api.resource.LoginException e) {
			e.printStackTrace();
			
		}
				
		return resolver;
	}

} 
**/

