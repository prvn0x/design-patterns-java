package com.designpatterns.strategy.vehicleselectionsystem;

public class PassengerVehicle extends Vehicle{
    PassengerVehicle(){
        super(new NormalDriveStrategy());
    }
}
