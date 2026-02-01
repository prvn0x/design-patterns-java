package com.designpatterns.liskov.vehiclehierarchydesign;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Vehicle> vehicleList = Arrays.asList(new Car(), new Bicycle(), new Motorcycle());
        for (Vehicle vehicle : vehicleList){
            System.out.println(vehicle.getWheels());
        }

        List<VehicleEngine> hasVehicleList = Arrays.asList(new Car(), new Motorcycle());
        for (VehicleEngine vehicle : hasVehicleList){
            System.out.println(vehicle.hasEngine());
        }
    }
}