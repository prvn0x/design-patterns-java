package com.designpatterns.observer.amazonstocknotification;

public interface StocksObservable {

    void addStock(NotificationObserver observer);
    void removeStock(NotificationObserver observer);
    void notifySubscribers();
    void setStock(int newStock);
    int getStock();
}
