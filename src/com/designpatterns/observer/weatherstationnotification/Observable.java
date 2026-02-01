package com.designpatterns.observer.weatherstationnotification;

public interface Observable {
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers();
    void setTemperature(double temperature);
}
