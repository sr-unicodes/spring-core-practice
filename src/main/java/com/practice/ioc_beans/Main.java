package com.practice.ioc_beans;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class)) {
            CheckoutService service = context.getBean(CheckoutService.class);
            service.checkout(1500.0);
        }
    }
}
