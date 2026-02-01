package com.designpatterns.observer.amazonstocknotification;

public class EmailAlertObserver implements NotificationObserver {

    private String emailId;
    private StocksObservable stocksObservable;

    // Constructor Injection
    public EmailAlertObserver(StocksObservable stocksObservable, String emailId) {
        this.stocksObservable = stocksObservable;
        this.emailId = emailId;
    }

    @Override
    public void update(){
        System.out.println("Inside Email Alert Observer");
        System.out.println("Sending Alert to Email Id: " + emailId);
    }
}
