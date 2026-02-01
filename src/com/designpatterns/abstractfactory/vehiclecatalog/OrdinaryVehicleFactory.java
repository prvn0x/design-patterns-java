package com.designpatterns.abstractfactory.vehiclecatalog;

public class OrdinaryVehicleFactory {
    public Vehicle fetchVehicle(String vehicleType){

        return switch (vehicleType) {
            case "Swift" -> new Swift();
            case "Honda" -> new Honda();
            default -> null;
        };
    }
}
