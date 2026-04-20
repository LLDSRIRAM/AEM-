package com.karthik.newsportal.core.servlets;

import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import javax.jcr.Node;
import javax.servlet.Servlet;
import javax.servlet.ServletException;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.LoginException;
import org.apache.sling.api.resource.PersistenceException;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ResourceResolverFactory;
import org.apache.sling.api.resource.ResourceUtil;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;

import org.osgi.framework.Constants;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(
    service = Servlet.class,
    property = {
        Constants.SERVICE_DESCRIPTION + "=Contact Form CRUD Servlet",
        "sling.servlet.paths=/bin/contactForm",
        "sling.servlet.methods=GET",
        "sling.servlet.methods=POST"
    }
)
public class ContactFormServlet extends SlingAllMethodsServlet {

    private static final Logger LOG = LoggerFactory.getLogger(ContactFormServlet.class);
    private static final long serialVersionUID = 1L;

    private static final String SUBSERVICE_NAME = "page-writer-svc";
    private static final String DATA_ROOT = "/var/newsportal/contactdata";

    @Reference
    private ResourceResolverFactory resolverFactory;

    // ========================= GET =========================
    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws ServletException, IOException {

        response.getWriter().write("ContactForm Servlet is running");
    }

    // ========================= POST =========================
    @Override
    protected void doPost(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try (ResourceResolver resolver = getServiceResolver()) {

            LOG.info("Running as user: {}", resolver.getUserID());

            if ("delete".equalsIgnoreCase(action)) {
                handleDelete(request, response, resolver);
            } else if ("update".equalsIgnoreCase(action)) {
                handleUpdate(request, response, resolver);
            } else {
                handleCreate(request, response, resolver); // default
            }

        } catch (Exception e) {
            LOG.error("Error in servlet", e);
            response.setStatus(500);
            response.getWriter().write("Error: " + e.getMessage());
        }
    }

    // ========================= CREATE =========================
    private void handleCreate(SlingHttpServletRequest request,
                              SlingHttpServletResponse response,
                              ResourceResolver resolver) throws IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String message = request.getParameter("message");

        try {
            Resource root = ResourceUtil.getOrCreateResource(
                    resolver,
                    DATA_ROOT,
                    Collections.singletonMap("jcr:primaryType", (Object) "nt:unstructured"),
                    "nt:unstructured",
                    true
            );

            String nodeName = "record-" + System.currentTimeMillis();

            Map<String, Object> props = new HashMap<>();
            props.put("name", name);
            props.put("email", email);
            props.put("message", message);

            resolver.create(root, nodeName, props);
            resolver.commit();

            LOG.info("Created record: {}", nodeName);
            response.getWriter().write("created:" + nodeName);

        } catch (PersistenceException e) {
            LOG.error("Create failed", e);
            response.setStatus(500);
        }
    }

    // ========================= UPDATE =========================
    private void handleUpdate(SlingHttpServletRequest request,
                              SlingHttpServletResponse response,
                              ResourceResolver resolver) throws IOException {

        String recordId = request.getParameter("recordId");
        String path = DATA_ROOT + "/" + recordId;

        Resource resource = resolver.getResource(path);

        if (resource == null) {
            response.setStatus(404);
            response.getWriter().write("Record not found");
            return;
        }

        try {
            Node node = resource.adaptTo(Node.class);

            node.setProperty("name", request.getParameter("name"));
            node.setProperty("email", request.getParameter("email"));
            node.setProperty("message", request.getParameter("message"));

            node.getSession().save();

            LOG.info("Updated record: {}", recordId);
            response.getWriter().write("updated:" + recordId);

        } catch (Exception e) {
            LOG.error("Update failed", e);
            response.setStatus(500);
        }
    }

    // ========================= DELETE =========================
    private void handleDelete(SlingHttpServletRequest request,
                              SlingHttpServletResponse response,
                              ResourceResolver resolver) throws IOException {

        String recordId = request.getParameter("recordId");
        String path = DATA_ROOT + "/" + recordId;

        Resource resource = resolver.getResource(path);

        if (resource == null) {
            response.setStatus(404);
            response.getWriter().write("Record not found");
            return;
        }

        try {
            resolver.delete(resource);
            resolver.commit();

            LOG.info("Deleted record: {}", recordId);
            response.getWriter().write("deleted:" + recordId);

        } catch (PersistenceException e) {
            LOG.error("Delete failed", e);
            response.setStatus(500);
        }
    }

    // ========================= SERVICE RESOLVER =========================
    private ResourceResolver getServiceResolver() throws LoginException {
        Map<String, Object> authInfo = Collections.singletonMap(
                ResourceResolverFactory.SUBSERVICE,
                (Object) SUBSERVICE_NAME
        );
        return resolverFactory.getServiceResourceResolver(authInfo);
    }
}