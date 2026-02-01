package com.designpatterns.observer.amazonstocknotification;

/*
Amazon product page with "Notify Me" functionality - when a product goes from "Out of Stock" to "Available",
all subscribed customers should receive notifications.
*/
public class Main {
    public static void main(String[] args) {

        IphoneObservableImpl iphone = new IphoneObservableImpl();

        NotificationObserver observer = new EmailAlertObserver(iphone, "xyzObserver@gmail.com");

        iphone.addStock(observer);

        iphone.setStock(10);
    }
}
