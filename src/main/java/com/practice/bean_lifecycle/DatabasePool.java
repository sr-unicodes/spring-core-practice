package com.practice.bean_lifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class DatabasePool {
    public DatabasePool() {
        System.out.println("1.DatabasePool Constructor");
    }

    @PostConstruct
    public void initPool() {
        System.out.println("2.DatabasePool initialized");
    }

    public void query() {
        System.out.println("3.DatabasePool running query");
    }

    @PreDestroy
    public void closePool() {
        System.out.println("4.DatabasePool closed");
    }
}
