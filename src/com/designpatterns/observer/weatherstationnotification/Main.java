package com.designpatterns.observer.weatherstationnotification;

public class Main {
    public static void main(String[] args) {

        TemperatureImpl temperatureImpl = new TemperatureImpl();

        MobileObserverImpl mobileObserver = new MobileObserverImpl("123456789",  temperatureImpl);

        temperatureImpl.addObserver(mobileObserver);

        temperatureImpl.setTemperature(65);
    }
}
