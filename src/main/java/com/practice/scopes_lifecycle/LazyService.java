package com.practice.scopes_lifecycle;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class LazyService {

    public LazyService() {
        System.out.println("LazyService constructed");

    }

    public void ping() {
        System.out.println("LazyService pinged");
    }
}
