package com.designpatterns.nullobject.main;

public class VehicleFactory {

    public Vehicle createVehicle(String type){
        if (type.equalsIgnoreCase("Car")){
            return new Car();
        } else if (type.equalsIgnoreCase("Bike")){
            return new Bike();
        } else {
            return new NullVehicle();
        }
    }
}
