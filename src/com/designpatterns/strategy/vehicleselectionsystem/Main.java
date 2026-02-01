package com.designpatterns.strategy.vehicleselectionsystem;

public class Main {
    public static void main(String[] args) {
        Vehicle sportsCar = new SportsCar();
        sportsCar.drive();

        Vehicle normalVehicle = new PassengerVehicle();
        normalVehicle.drive();
    }
}