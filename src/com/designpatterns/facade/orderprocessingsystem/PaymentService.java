package com.designpatterns.facade.orderprocessingsystem;

public class PaymentService {

    public void processPayment(int payment){
        System.out.println("Processing payment of amount: " + payment);
        // Logic to process payment
    }
}
