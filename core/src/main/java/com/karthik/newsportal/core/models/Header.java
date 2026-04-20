package com.karthik.newsportal.core.models;

import java.util.List;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
    adaptables = Resource.class,
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class Header {

    @ValueMapValue
    private String text;

    @ValueMapValue
    private String path;

    @ValueMapValue
    private String checkbox;

    @ChildResource(name = "multi")
    private List<Header1> multi;

    public String getText() {
        return text;
    }

    public String getPath() {
        return path;
    }

    public String getCheckbox() {
        return checkbox;
    }

    public List<Header1> getMulti() {
        return multi != null ? multi : java.util.Collections.emptyList();
    }
}