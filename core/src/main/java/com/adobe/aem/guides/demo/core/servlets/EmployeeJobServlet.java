
package com.adobe.aem.guides.demo.core.servlets;

import com.adobe.aem.guides.demo.core.jobs.EmployeeJobService;

import java.io.IOException;

import javax.servlet.Servlet;
import javax.servlet.ServletException;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

@Component(
    service = Servlet.class,
    property = {
        "sling.servlet.paths=/bin/employee-job",
        "sling.servlet.methods=POST"
    }
)
public class EmployeeJobServlet extends SlingAllMethodsServlet {

    @Reference
    private EmployeeJobService employeeJobService;

    @Override
    protected void doPost(
        SlingHttpServletRequest request,
        SlingHttpServletResponse response
    ) throws ServletException, IOException {

        String employeeName = request.getParameter("employeeName");

        employeeJobService.createEmployeeJob(employeeName);

        response.setContentType("text/plain");
        response.getWriter().write("Employee job submitted successfully!");
    }
}
