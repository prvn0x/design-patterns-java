package com.designpatterns.liskov.vehiclehierarchydesign;

public class Bicycle extends Vehicle{

    @Override
    int getWheels(){
        return 2;
    }
}
