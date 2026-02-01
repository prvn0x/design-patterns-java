package com.designpatterns.factory.fetchshape;

public class Main {
    public static void main(String[] args) {
        ShapeFactory shapeFactory = new ShapeFactory();

        Shape circle = shapeFactory.fetchShape("CIRCLE");
        circle.draw();

        Shape rectangle = shapeFactory.fetchShape("RECTANGLE");
        rectangle.draw();
    }
}
