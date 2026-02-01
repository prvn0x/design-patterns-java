package com.designpatterns.state.vendingmachine;

// ItemShelf represents a slot in the vending machine holding an item.
public class ItemShelf {
    int code;
    Item item;
    boolean soldOut;

    // Constructor initializes shelf with code and marks it as sold out.
    public ItemShelf(int code) {
        this.code = code;
        this.soldOut = true;
    }

    // Getters and setters for shelf properties.
    public int getCode() { return code; }
    public Item getItem() { return item; }
    public boolean isSoldOut() { return soldOut; }
    public void setItem(Item item) { this.item = item; }
    public void setSoldOut(boolean soldOut) { this.soldOut = soldOut; }
}
