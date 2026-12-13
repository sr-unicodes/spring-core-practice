package com.practice.scopes_lifecycle;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class ServiceA {
    private final ServiceB serviceB;

    public ServiceA(@Lazy ServiceB serviceB) {

        this.serviceB = serviceB;
    }

    public void greetFromA() {
        System.out.println("Greet from a!");
    }
}
