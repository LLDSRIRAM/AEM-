package com.karthik.newsportal.core.sriram;

import java.io.IOException;

import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.metatype.annotations.Designate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service = SriramService.class ,immediate = true)
@Designate(ocd = RamConfiguration.class)
public class SriramService {
	
private static final Logger Log = LoggerFactory.getLogger(SriramService.class);
	
	private String articleRestUrl;
	
	@Activate
	public void activate(RamConfiguration config){
		Log.info("SriramService -- Inside the Activated Method");
		this.articleRestUrl = config.restAPIurl();
		
	}
	
	@Modified
	public void update(RamConfiguration config){
		Log.info("SriramService -- Inside the update Method");
		this.articleRestUrl = config.restAPIurl();
		
	}
	
	public String getarticle() {
		CloseableHttpClient httpclient = HttpClients.createDefault();
		HttpGet Request = new HttpGet(articleRestUrl);
		String result = null;
		try {
			CloseableHttpResponse response = httpclient.execute(Request);
			HttpEntity entity = response.getEntity();
			if(entity!=null) {
				
				result = EntityUtils.toString(entity);
			}
		}
			catch(IOException e) {
				e.printStackTrace();
			}
		
		return result;
		
	}

}
