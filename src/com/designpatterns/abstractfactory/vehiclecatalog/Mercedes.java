package com.designpatterns.abstractfactory.vehiclecatalog;

public class Mercedes implements Vehicle {

    @Override
    public void manufacture() {
        System.out.println("Manufacturing a Mercedes car.");
    }
}
