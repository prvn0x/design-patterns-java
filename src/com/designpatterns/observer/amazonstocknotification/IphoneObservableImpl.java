package com.designpatterns.observer.amazonstocknotification;

import java.util.ArrayList;
import java.util.List;

public class IphoneObservableImpl implements StocksObservable{

    private List<NotificationObserver> observerList = new ArrayList<>();
    private int stockCount = 0;

    @Override
    public void addStock(NotificationObserver observer){
        observerList.add(observer);
    }

    @Override
    public void removeStock(NotificationObserver observer) {
        observerList.remove(observer);
    }

    @Override
    public void notifySubscribers() {
        for (NotificationObserver observer : observerList) {
            observer.update();
        }
    }

    @Override
    public void setStock(int newStock) {

        if (stockCount == 0 && newStock > 0) {
            stockCount = newStock;
            notifySubscribers();
        }

    }

    @Override
    public int getStock() {
        return stockCount;
    }

}
