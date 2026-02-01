package com.designpatterns.observer.weatherstationnotification;

public class MobileObserverImpl implements Observer {

    String mobileNumber;
    Observable observable;

    MobileObserverImpl(String mobileNumber, Observable observable){
        this.mobileNumber = mobileNumber;
        this.observable = observable;
    }

    @Override
    public void update() {
        System.out.println("Inside Email Alert Observer");
        System.out.println("Sending Alert to Mobile Id: " + mobileNumber);
    }
}
