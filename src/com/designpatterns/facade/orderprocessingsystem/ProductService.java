package com.designpatterns.facade.orderprocessingsystem;

public class ProductService {
    public boolean checkProductAvailability(int productId, int quantity) {
        System.out.println("Checking availability for product: " + productId);
        // Logic to check product availability
        return true;
    }

    public int getProduct(int productId) {
        System.out.println("Getting details for product: " + productId);
        // Logic to get product details
        return 1;
    }

}
