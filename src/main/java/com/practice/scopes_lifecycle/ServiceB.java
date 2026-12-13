package com.practice.scopes_lifecycle;

import org.springframework.stereotype.Component;

@Component
public class ServiceB {
    private final ServiceA serviceA;

    public ServiceB(ServiceA serviceA) {

        this.serviceA = serviceA;
    }

    public void callA() {
        serviceA.greetFromA();
    }

}
