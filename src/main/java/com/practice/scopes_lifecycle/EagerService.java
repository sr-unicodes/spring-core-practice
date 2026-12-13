package com.practice.scopes_lifecycle;

import org.springframework.stereotype.Component;

@Component
public class EagerService {

    public EagerService() {
        System.out.println("EagerService constructed");
    }
}
