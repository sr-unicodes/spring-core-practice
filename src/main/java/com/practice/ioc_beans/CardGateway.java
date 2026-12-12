package com.practice.ioc_beans;

import org.springframework.stereotype.Component;

@Component
public class CardGateway implements PaymentGateway {

    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " via Card");
    }

}
