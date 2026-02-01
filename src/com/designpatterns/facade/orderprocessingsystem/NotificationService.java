package com.designpatterns.facade.orderprocessingsystem;

public class NotificationService {

    public void sendOrderConfirmation(int orderId){
        System.out.println("Sending order confirmation for order: " + orderId);
        // Logic to send order confirmation
    }
}
