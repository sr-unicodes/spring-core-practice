package com.practice.ioc_beans;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class CheckoutService {
    private final PaymentGateway paymentGateway;
    private final DateTimeFormatter formatter;

    public CheckoutService(@Qualifier("cardGateway") PaymentGateway paymentGateway, DateTimeFormatter formatter) {

        this.paymentGateway = paymentGateway;
        this.formatter = formatter;
    }

    public void checkout(double amount) {
        String timestamp = LocalDateTime.now().format(formatter);
        System.out.println("Date and Time: " + timestamp);
        paymentGateway.pay(amount);
    }
}
