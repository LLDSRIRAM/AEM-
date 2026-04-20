package com.karthik.newsportal.core.models;

import java.util.List;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Exporter;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import java.util.Date;
import java.text.SimpleDateFormat;


@Model(adaptables = {Resource.class, SlingHttpServletRequest.class},
resourceType = "newsportal/components/sriram",
defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)

@Exporter(extensions = "json" ,name = "jackson")

public class RamDetailsModel {

	@ValueMapValue
    public String title;

    @ValueMapValue
    public String desc;

    @ValueMapValue
    public String image;

	 @ValueMapValue
    private Date dob;
    
    @ChildResource
    List<RelatedRamImpModel> multiple;

	public String getTitle() {
		return title;
	}

	public String getDesc() {
		return desc;
	}

	public String getImage() {
		return image;
	}

	public String getDOB() {
    if (dob != null) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(dob);
    }
    return "";
}

	public List<RelatedRamImpModel> getMultiple() {
		return multiple;
	}
    

}
