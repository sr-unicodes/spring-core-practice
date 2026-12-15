package com.practice.bean_lifecycle;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(LifecycleConfig.class)) {

            System.out.println(" Container Started ");
            context.getBean(DatabasePool.class).query();
            context.getBean(ExportTask.class);
            context.getBean(ExportTask.class);
            context.getBean(ReportGenerator.class).generate();

            System.out.println(" Closing Container ");
        }
    }
}
