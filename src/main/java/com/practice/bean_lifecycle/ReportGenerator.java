package com.practice.bean_lifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class ReportGenerator {
    public ReportGenerator() {
        System.out.println("ReportGenerator Constructor");
    }

    @PostConstruct
    public void init() {
        System.out.println("ReportGenerator initialized");
    }

    public void generate() {
        System.out.println("Generating report");
    }

    @PreDestroy
    public void close() {
        System.out.println("ReportGenerator closed");
    }
}
