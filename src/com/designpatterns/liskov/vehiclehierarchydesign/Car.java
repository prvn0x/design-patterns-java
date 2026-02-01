package com.designpatterns.liskov.vehiclehierarchydesign;

public class Car extends VehicleEngine {

    @Override
    int getWheels(){
        return 4;
    }

}
