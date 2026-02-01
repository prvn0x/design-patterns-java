package com.designpatterns.state.vendingmachine;

// Coin enum represents different coin denominations accepted by the vending machine.
// Using enum provides type safety and restricts coin values to predefined constants.
public enum Coin {
    PENNY(1),
    NICKEL(5),
    DIME(10),
    QUARTER(25);

    public int value;

    // Constructor assigns the value to each coin type.
    Coin(int value) {
        this.value = value;
    }
}
