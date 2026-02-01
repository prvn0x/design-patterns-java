package com.designpatterns.abstractfactory.vehiclecatalog;

public class Swift implements Vehicle{
    @Override
    public void manufacture() {
        System.out.println("Manufacturing a Swift car.");
    }
}
