package com.designpatterns.visitor.ecommercesystem;

import java.util.ArrayList;
import java.util.List;

public class EcommerceDemo {
    public static void main(String[] args) {
        // Create products
        List<Product> products = new ArrayList<>();
        products.add(new Book("Design Patterns", 45.00, "ISBN-12345"));
        products.add(new Electronics("Laptop", 1200.00, 24));
        products.add(new Clothing("T-Shirt", 25.00, "M", "Nike"));
        products.add(new Book("Clean Code", 40.00, "ISBN-67890"));
        products.add(new Electronics("Smartphone", 800.00, 12));

        // Generate Reports
        System.out.println("=== GENERATING PRODUCT REPORTS ===\n");
        ProductVisitor reportVisitor = new ReportGenerationVisitor();
        for (Product product : products) {
            product.accept(reportVisitor);
        }

        // Calculate Taxes
        System.out.println("\n=== CALCULATING TAXES ===\n");
        TaxCalculationVisitor taxVisitor = new TaxCalculationVisitor();
        for (Product product : products) {
            product.accept(taxVisitor);
        }
        System.out.println("\nTotal Tax: $" + String.format("%.2f", taxVisitor.getTotalTax()));

        // Apply Discounts
        System.out.println("\n=== APPLYING DISCOUNTS ===\n");
        DiscountVisitor discountVisitor = new DiscountVisitor();
        for (Product product : products) {
            product.accept(discountVisitor);
        }
        System.out.println("\nTotal Discount: $" + String.format("%.2f", discountVisitor.getTotalDiscount()));
    }
}
