package com.designpatterns.visitor.ecommercesystem;

public interface Product {
    void accept(ProductVisitor visitor);
    String getName();
    double getPrice();
}
