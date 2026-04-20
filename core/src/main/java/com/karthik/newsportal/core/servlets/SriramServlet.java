package com.karthik.newsportal.core.servlets;

import java.io.IOException;

import javax.servlet.Servlet;
import javax.servlet.ServletException;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.osgi.service.component.annotations.Component;
import org.apache.sling.servlets.annotations.SlingServletPaths;

@Component(service = Servlet.class, immediate = true)
@SlingServletPaths(value = { "/bin/newsportal/sriram/Servlet" })
public class SriramServlet extends SlingAllMethodsServlet {
	
	@Override
	protected void doGet(SlingHttpServletRequest request,SlingHttpServletResponse response)
			throws ServletException, IOException {
		response.getWriter().write("Response from Resource Sriram Servlet -- GET");
	}

	@Override
	protected void doPost(SlingHttpServletRequest request,SlingHttpServletResponse response)
			throws ServletException, IOException {
		response.getWriter().write("Response from Resource Sriram Servlet -- POST");
	}
	
	@Override
	protected void doPut(SlingHttpServletRequest request,SlingHttpServletResponse response)
			throws ServletException, IOException {
		response.getWriter().write("Response from Resource ArticleServlet -- PUT");
	}

	@Override
	protected void doDelete(SlingHttpServletRequest request,SlingHttpServletResponse response)
			throws ServletException, IOException {
		response.getWriter().write("Response from Resource ArticleServlet -- DELETE");
	}

}
