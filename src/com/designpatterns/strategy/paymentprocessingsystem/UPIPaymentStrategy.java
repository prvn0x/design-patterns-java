package com.designpatterns.strategy.paymentprocessingsystem;

public class UPIPaymentStrategy implements PaymentStrategy{

    @Override
    public void processPayment() {
        System.out.println("You've selected UPI payment...");
    }
}
