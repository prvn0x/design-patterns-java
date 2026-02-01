package com.designpatterns.visitor.ecommercesystem;

public class DiscountVisitor implements ProductVisitor {
    private double totalDiscount = 0;

    @Override
    public void visit(Book book) {
        // Books get 10% discount
        double discount = book.getPrice() * 0.10;
        totalDiscount += discount;
        System.out.println("Book '" + book.getName() + "' - Discount: $" + String.format("%.2f", discount) + " (10%)");
        System.out.println("Final Price: $" + String.format("%.2f", book.getPrice() - discount));
    }

    @Override
    public void visit(Electronics electronics) {
        // Electronics get 15% discount
        double discount = electronics.getPrice() * 0.15;
        totalDiscount += discount;
        System.out.println("Electronics '" + electronics.getName() + "' - Discount: $" + String.format("%.2f", discount) + " (15%)");
        System.out.println("Final Price: $" + String.format("%.2f", electronics.getPrice() - discount));
    }

    @Override
    public void visit(Clothing clothing) {
        // Clothing gets 20% discount
        double discount = clothing.getPrice() * 0.20;
        totalDiscount += discount;
        System.out.println("Clothing '" + clothing.getName() + "' - Discount: $" + String.format("%.2f", discount) + " (20%)");
        System.out.println("Final Price: $" + String.format("%.2f", clothing.getPrice() - discount));
    }

    public double getTotalDiscount() {
        return totalDiscount;
    }
}
