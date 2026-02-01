package com.designpatterns.strategy.vehicleselectionsystem;

public class Vehicle {

    DriveStrategy driveStrategy;

    // Constructor Injection (Dependency Injection)
    // It involves providing an object's dependencies through its constructor at the time of its creation
    Vehicle(DriveStrategy driveStrategy){
        this.driveStrategy = driveStrategy;
    }

    void drive(){
        driveStrategy.drive();
    }
}
