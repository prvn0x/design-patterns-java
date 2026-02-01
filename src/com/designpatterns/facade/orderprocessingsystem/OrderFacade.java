package com.designpatterns.facade.orderprocessingsystem;

public class OrderFacade {

    private PaymentService paymentService;
    private InvoiceService invoiceService;
    private NotificationService notificationService;

    public OrderFacade() {
        this.paymentService = new PaymentService();
        this.invoiceService = new InvoiceService();
        this.notificationService = new NotificationService();
    }

    public void processOrder(int orderId, int paymentAmount) {
        paymentService.processPayment(paymentAmount);
        invoiceService.generateInvoice(orderId);
        notificationService.sendOrderConfirmation(orderId);
    }
}
