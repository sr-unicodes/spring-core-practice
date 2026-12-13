package com.practice.scopes_lifecycle;


import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Main {
    public static void main(String[] args) {
        System.out.println("Booting Spring Container (Eager Beans)");

        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ScopeConfig.class)) {
            System.out.println("Container Started\n");

            System.out.println("1. Lazy Initialization");
            context.getBean(LazyService.class).ping();

            System.out.println("\n2. Prototype Scope");
            AuditToken t1 = context.getBean(AuditToken.class);
            AuditToken t2 = context.getBean(AuditToken.class);

            System.out.println("Same instance (t1 == t2)? " + (t1 == t2));
            System.out.println("token 1: " + t1.getTokenId());
            System.out.println("token 2: " + t2.getTokenId());

            System.out.println("\n3. Singleton Injecting Prototype (ObjectProvider Fix)");
            OrderProcessor processor = context.getBean(OrderProcessor.class);
            processor.processOrder();
            processor.processOrder();

            System.out.println("\n4. Circular Dependency (@Lazy Fix)");
            context.getBean(ServiceB.class).callA();
        }
    }
}

