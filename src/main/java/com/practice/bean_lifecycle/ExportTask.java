package com.practice.bean_lifecycle;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Scope("prototype")
public class ExportTask {
    private final String taskId;

    public ExportTask() {
        this.taskId = UUID.randomUUID().toString().substring(0, 8);
        System.out.println("ExportTask constructed: " + taskId);
    }

    @PostConstruct
    public void init() {
        System.out.println("ExportTask initialized: " + taskId);
    }

    @PreDestroy
    public void destroy() {
        System.out.println("ExportTask destroyed: " + taskId);
    }
}
