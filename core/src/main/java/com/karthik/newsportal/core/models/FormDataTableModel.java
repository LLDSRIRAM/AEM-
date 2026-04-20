package com.karthik.newsportal.core.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.apache.sling.api.resource.LoginException;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ResourceResolverFactory;
import org.apache.sling.api.resource.ValueMap;

import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;

import org.osgi.service.component.annotations.Reference;

@Model(
    adaptables = Resource.class,
    resourceType = "newsportal/components/Content/formdatatable",
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class FormDataTableModel {

    private static final String DATA_ROOT = "/var/newsportal/contactdata";
    private static final String SUBSERVICE = "page-writer";

    @Reference
    private ResourceResolverFactory resolverFactory;

    public List<Record> getRecords() {

        List<Record> list = new ArrayList<>();

        ResourceResolver resolver = null;

        try {
            Map<String, Object> params = Collections.singletonMap(
                ResourceResolverFactory.SUBSERVICE, (Object) SUBSERVICE
            );

            resolver = resolverFactory.getServiceResourceResolver(params);

            Resource root = resolver.getResource(DATA_ROOT);

            if (root == null) {
                return list;
            }

            for (Resource child : root.getChildren()) {

                ValueMap vm = child.getValueMap();

                list.add(new Record(
                    child.getName(),
                    vm.get("name", ""),
                    vm.get("email", ""),
                    vm.get("message", "")
                ));
            }

        } catch (LoginException e) {
            e.printStackTrace();
        } finally {
            if (resolver != null && resolver.isLive()) {
                resolver.close();
            }
        }

        return list;
    }

    public static class Record {

        private final String id;
        private final String name;
        private final String email;
        private final String message;

        public Record(String id, String name, String email, String message) {
            this.id = id;
            this.name = name;
            this.email = email;
            this.message = message;
        }

        public String getId() { return id; }
        public String getName() { return name; }
        public String getEmail() { return email; }
        public String getMessage() { return message; }
    }
}