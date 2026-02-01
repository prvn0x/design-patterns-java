package com.designpatterns.liskov.vehiclehierarchydesign;

public class Motorcycle extends VehicleEngine {

    @Override
    int getWheels(){
        return 2;
    }

}
