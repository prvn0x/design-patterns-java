package com.designpatterns.nullobject.main;

public class Bike implements Vehicle{

    @Override
    public  int getFuelTankCapacity() {
        return 20;
    }
    @Override
    public int getSeatingCapacity() {
        return 2;
    }
}
