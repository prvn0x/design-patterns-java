package com.designpatterns.observer.weatherstationnotification;

import java.util.ArrayList;
import java.util.List;

public class TemperatureImpl implements Observable {

    private double currentTemperature;
    List<Observer> observers = new ArrayList<>();

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update();
        }
    }

    @Override
    public void setTemperature(double updatedTemperature) {
        if (currentTemperature != updatedTemperature) {
            currentTemperature = updatedTemperature;
            notifyObservers();
        }
    }
}
