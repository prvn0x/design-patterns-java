package com.designpatterns.factory.fetchshape;

public class Rectangle implements Shape {

    @Override
    public void draw() {
        System.out.println("Drawing a Rectangle");
    }
}
