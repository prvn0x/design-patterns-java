package com.designpatterns.strategy.paymentprocessingsystem;

public class CardPayment extends Payment{
    CardPayment() {
        super(new CardPaymentStrategy());
    }
}
