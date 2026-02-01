package com.designpatterns.abstractfactory.vehiclecatalog;

public class BMW implements Vehicle {

    @Override
    public void manufacture() {
        System.out.println("Manufacturing a BMW car.");
    }
}
