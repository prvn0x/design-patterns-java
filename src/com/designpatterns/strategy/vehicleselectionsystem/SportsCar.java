package com.designpatterns.strategy.vehicleselectionsystem;

public class SportsCar extends Vehicle{
    SportsCar(){
        super(new SportDriveStrategy());
    }
}
