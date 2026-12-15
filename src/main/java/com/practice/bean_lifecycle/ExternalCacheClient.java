package com.practice.bean_lifecycle;

public class ExternalCacheClient {
    public void open() {
        System.out.println("opens");
    }

    public void shutdown() {
        System.out.println("shutdown");
    }
}

