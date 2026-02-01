package com.designpatterns.strategy.paymentprocessingsystem;

public class UPIPayment extends Payment{

    public UPIPayment() {
        super(new UPIPaymentStrategy());
    }
}
