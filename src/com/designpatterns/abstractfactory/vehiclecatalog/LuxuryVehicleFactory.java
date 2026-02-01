package com.designpatterns.abstractfactory.vehiclecatalog;

public class LuxuryVehicleFactory {

    public Vehicle fetchVehicle(String vehicleType){

        return switch (vehicleType) {
            case "BMW" -> new BMW();
            case "Mercedes" -> new Mercedes();
            default -> null;
        };
    }
}
