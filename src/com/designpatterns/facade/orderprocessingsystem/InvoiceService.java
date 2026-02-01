package com.designpatterns.facade.orderprocessingsystem;

public class InvoiceService {

    public void generateInvoice(int orderId){
        System.out.println("Generating invoice for order: " + orderId);
        // Logic to generate invoice
    }
}
