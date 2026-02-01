package com.designpatterns.strategy.vehicleselectionsystem;

// Implement Concrete Strategies
public class SportDriveStrategy implements DriveStrategy {
    @Override
    public void drive() {
        System.out.println("Following VehicleSelectionSystem.SportDriveStrategy");
    }
}
