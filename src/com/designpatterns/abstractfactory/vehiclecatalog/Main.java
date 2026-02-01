package com.designpatterns.abstractfactory.vehiclecatalog;

public class Main {

    public static void main(String[] args){
        Object factory = VehicleFactoryProducer.getFactory("Luxury");

        if(factory instanceof LuxuryVehicleFactory luxuryFactory){
            Vehicle vehicle1 = luxuryFactory.fetchVehicle("BMW");
            vehicle1.manufacture();

            Vehicle vehicle2 = luxuryFactory.fetchVehicle("Mercedes");
            vehicle2.manufacture();
        }

        factory = VehicleFactoryProducer.getFactory("Ordinary");

        if(factory instanceof OrdinaryVehicleFactory ordinaryFactory){
            Vehicle vehicle1 = ordinaryFactory.fetchVehicle("Swift");
            vehicle1.manufacture();

            Vehicle vehicle2 = ordinaryFactory.fetchVehicle("Honda");
            vehicle2.manufacture();
        }
    }
}
