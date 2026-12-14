package com.practice.boot_core;

import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {

    private final PaymentProperties paymentProperties;

    public PaymentGateway(PaymentProperties paymentProperties) {
        this.paymentProperties = paymentProperties;
    }

    public void print() {
        System.out.println("type: " + paymentProperties.getType());
        System.out.println("retry count: " + paymentProperties.getRetryCount());
        System.out.println("enabled: " + paymentProperties.isEnabled());
        System.out.println("timeout: " + paymentProperties.getTimeout());
    }
}
