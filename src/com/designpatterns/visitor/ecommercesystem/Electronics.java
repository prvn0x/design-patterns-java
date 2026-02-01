package com.designpatterns.visitor.ecommercesystem;

public class Electronics implements Product {
    private String name;
    private double price;
    private int warrantyPeriod; // in months

    public Electronics(String name, double price, int warrantyPeriod) {
        this.name = name;
        this.price = price;
        this.warrantyPeriod = warrantyPeriod;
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

    public int getWarrantyPeriod() {
        return warrantyPeriod;
    }
}
