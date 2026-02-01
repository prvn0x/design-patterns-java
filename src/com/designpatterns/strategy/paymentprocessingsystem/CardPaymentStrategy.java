package com.designpatterns.strategy.paymentprocessingsystem;

public class CardPaymentStrategy implements PaymentStrategy {

    @Override
    public void processPayment() {
        System.out.println("You've selected Card payment...");
    }
}
