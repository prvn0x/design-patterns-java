package com.designpatterns.abstractfactory.vehiclecatalog;

public class VehicleFactoryProducer {

    public static Object getFactory(String choice){
        if("Luxury".equalsIgnoreCase(choice)){
            return new LuxuryVehicleFactory();
        } else if("Ordinary".equalsIgnoreCase(choice)){
            return new OrdinaryVehicleFactory();
        }
        return null;
    }
}
