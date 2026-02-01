package com.designpatterns.abstractfactory.vehiclecatalog;

public class Honda implements Vehicle{
    @Override
    public void manufacture() {
        System.out.println("Manufacturing a Honda car.");
    }
}
