
package com.adobe.aem.guides.demo.core.jobs;

import org.apache.sling.event.jobs.JobManager;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import java.util.HashMap;
import java.util.Map;

@Component(service = EmployeeJobService.class)
public class EmployeeJobService {
    @Reference
    private JobManager jobManager;
    public void createEmployeeJob(String employeeName) {
        Map<String, Object> properties = new HashMap<>();
        properties.put("employeeName", employeeName);
        jobManager.addJob("demo/employee", properties);
    }
}
