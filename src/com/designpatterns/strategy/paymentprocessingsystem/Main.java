package com.designpatterns.strategy.paymentprocessingsystem;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hey");
        Payment paymentMode = new UPIPayment();
        paymentMode.processPayment();

        Payment paymentMode2 = new CardPayment();
        paymentMode2.processPayment();
    }
}
