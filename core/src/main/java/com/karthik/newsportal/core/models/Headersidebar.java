package com.karthik.newsportal.core.models;

import java.util.List;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class Headersidebar {
    @ValueMapValue
    private String logoPath;
    @ValueMapValue
    private String logoMobileImage;
    @ValueMapValue
    private String logoLink;
    @ValueMapValue
    private String enableSwitch;

    @ChildResource
    private List<HeaderLinks> headerLinks;

    @ChildResource
    private List<SidebarNavigation> sidebarNavigation;

    public String getLogoPath() {
        return logoPath;
    }

    public String getLogoMobileImage() {
        return logoMobileImage;
    }

    public String getLogoLink() {
        return logoLink;
    }

    public String getEnableSwitch() {
        return enableSwitch;
    }

    public List<HeaderLinks> getHeaderLinks() {
        return headerLinks;
    }

    public List<SidebarNavigation> getSidebarNavigation() {
        return sidebarNavigation;
    }
}
