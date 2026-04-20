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
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;



@Component(service = RamSer.class, immediate = true)
@Designate(ocd = RamConf.class)
public class RamSer {
    private static final Logger log = LoggerFactory.getLogger(RamSer.class);
    private String articleRestUrl;

    @Activate
    public void activate(RamConf config){
        log.info("THis is activation method");
        this.articleRestUrl = config.restAPIUrl();

    }
    @Modified
    public void update(RamConf config){
        log.info("This method is updated");
        this.articleRestUrl = config.restAPIUrl();
    }

    public String getArticle(){
        CloseableHttpClient httpClient = HttpClients.createDefault();
        HttpGet Request = new HttpGet(articleRestUrl);
        String result = null;
        try{
            CloseableHttpResponse response = httpClient.execute(Request);
            HttpEntity entity = response.getEntity();
            if(entity!=null){
                result = EntityUtils.toString(entity);
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
        return result;
    }

}
