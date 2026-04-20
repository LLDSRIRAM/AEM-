package com.karthik.newsportal.core.models;

import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.apache.sling.api.resource.Resource;

@Model(adaptables = {Resource.class})

public class RelatedRamImpModel {
	
	@ValueMapValue
    public String textmulti;

	public String getTextmulti() {
		return textmulti;
	}

}
