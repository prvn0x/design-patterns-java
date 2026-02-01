package com.designpatterns.state.vendingmachine;

// Item represents a product in the vending machine.
public class Item {
    ItemType type;
    int price;

    // Constructor sets item type and price.
    public Item(ItemType type, int price) {
        this.type = type;
        this.price = price;
    }

    // Returns item type.
    public ItemType getType() { return type; }
    // Returns item price.
    public int getPrice() { return price; }
}
