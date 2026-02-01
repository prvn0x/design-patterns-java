package com.designpatterns.factory.fetchshape;

public class ShapeFactory {

    public Shape fetchShape(String shapeType){
        return switch (shapeType) {
            case "CIRCLE" -> new Circle();
            case "RECTANGLE" -> new Rectangle();
            default -> null;
        };
    }
}
