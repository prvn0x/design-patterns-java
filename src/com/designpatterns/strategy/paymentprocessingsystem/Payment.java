package com.designpatterns.strategy.paymentprocessingsystem;

public class Payment {

    PaymentStrategy strategy;
    Payment(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void processPayment() {
        strategy.processPayment();
    }
}
