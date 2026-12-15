package com.practice.bean_lifecycle;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.practice.bean_lifecycle")
public class LifecycleConfig {

    @Bean(initMethod = "open", destroyMethod = "shutdown")
    public ExternalCacheClient externalCacheClient() {
        return new ExternalCacheClient();
    }
}
