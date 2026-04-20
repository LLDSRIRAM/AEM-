package com.karthik.newsportal.core.models;

import java.util.List;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class Carousel {
    @ValueMapValue
    private String textmulti;
    @ValueMapValue
    private String path;
    @ChildResource
    private List<Carousel1> nestedmultifield;

    public String getTextmulti() {
        return textmulti;
    }

    public String getPath() {
        return path;
    }

    public List<Carousel1> getNestedmultifield() {
        return nestedmultifield;
    }

}
