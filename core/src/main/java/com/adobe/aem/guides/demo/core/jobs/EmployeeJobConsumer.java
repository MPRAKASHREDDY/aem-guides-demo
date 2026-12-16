
package com.adobe.aem.guides.demo.core.jobs;

import org.apache.sling.event.jobs.Job;
import org.apache.sling.event.jobs.consumer.JobConsumer;
import org.osgi.service.component.annotations.Component;

@Component(
    service = JobConsumer.class,
    property = {
        JobConsumer.PROPERTY_TOPICS + "=demo/employee"
    }
)
public class EmployeeJobConsumer implements JobConsumer {

    @Override
    public JobResult process(Job job) {

        String employeeName = job.getProperty("employeeName", String.class);

        System.out.println("Employee Name: " + employeeName);

        return JobResult.OK;
    }
}
