package com.designpatterns.visitor.ecommercesystem;

public class Clothing implements Product {
    private String name;
    private double price;
    private String size;
    private String brand;

    public Clothing(String name, double price, String size, String brand) {
        this.name = name;
        this.price = price;
        this.size = size;
        this.brand = brand;
    }

    @Override
    public void accept(ProductVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return price;
    }

    public String getSize() {
        return size;
    }

    public String getBrand() {
        return brand;
    }
}
