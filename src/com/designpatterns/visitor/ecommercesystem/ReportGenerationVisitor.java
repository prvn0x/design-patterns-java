package com.designpatterns.visitor.ecommercesystem;

public class ReportGenerationVisitor implements ProductVisitor {

    @Override
    public void visit(Book book) {
        System.out.println("=== Book Report ===");
        System.out.println("Name: " + book.getName());
        System.out.println("Price: $" + book.getPrice());
        System.out.println("ISBN: " + book.getIsbn());
        System.out.println("==================\n");
    }

    @Override
    public void visit(Electronics electronics) {
        System.out.println("=== Electronics Report ===");
        System.out.println("Name: " + electronics.getName());
        System.out.println("Price: $" + electronics.getPrice());
        System.out.println("Warranty: " + electronics.getWarrantyPeriod() + " months");
        System.out.println("========================\n");
    }

    @Override
    public void visit(Clothing clothing) {
        System.out.println("=== Clothing Report ===");
        System.out.println("Name: " + clothing.getName());
        System.out.println("Price: $" + clothing.getPrice());
        System.out.println("Size: " + clothing.getSize());
        System.out.println("Brand: " + clothing.getBrand());
        System.out.println("======================\n");
    }
}
