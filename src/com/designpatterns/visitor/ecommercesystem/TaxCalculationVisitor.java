package com.designpatterns.visitor.ecommercesystem;

public class TaxCalculationVisitor implements ProductVisitor {
    private double totalTax = 0;

    @Override
    public void visit(Book book) {
        // Books have 5% tax
        double tax = book.getPrice() * 0.05;
        totalTax += tax;
        System.out.println("Book '" + book.getName() + "' - Tax: $" + String.format("%.2f", tax) + " (5%)");
    }

    @Override
    public void visit(Electronics electronics) {
        // Electronics have 18% tax
        double tax = electronics.getPrice() * 0.18;
        totalTax += tax;
        System.out.println("Electronics '" + electronics.getName() + "' - Tax: $" + String.format("%.2f", tax) + " (18%)");
    }

    @Override
    public void visit(Clothing clothing) {
        // Clothing has 12% tax
        double tax = clothing.getPrice() * 0.12;
        totalTax += tax;
        System.out.println("Clothing '" + clothing.getName() + "' - Tax: $" + String.format("%.2f", tax) + " (12%)");
    }

    public double getTotalTax() {
        return totalTax;
    }
}
