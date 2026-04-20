package com.karthik.newsportal.core.sriram;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;


@ObjectClassDefinition
public @interface RamConf {
    @AttributeDefinition(name = "ram url path", description  = "This is the simple path")
    public String restAPIUrl()
    default "http://gorest/co.in.public/v2/posts";

}
