package com.designpatterns.state.vendingmachine;

import java.util.ArrayList;
import java.util.List;

// VendingMachine class acts as the context in the State Design Pattern.
// It maintains the current state and delegates user actions to the state object.
// Uses Java features: interfaces (State), encapsulation, collections (List), and object-oriented design.
public class VendingMachine {
    // Current state of the vending machine (Idle, HasMoney, Selection, Dispensing).
    private State vendingMachineState;
    // Inventory holds all items and their availability.
    private Inventory inventory;
    // List to store coins inserted by the user.
    private List<Coin> coinList;

    // Constructor initializes the machine to IdleState, creates inventory and coin list.
    public VendingMachine() {
        vendingMachineState = new IdleState();
        inventory = new Inventory(10);
        coinList = new ArrayList<>();
    }

    // Delegates the action of pressing the insert coin button to the current state.
    public void pressInsertCoinButton() throws Exception {
        vendingMachineState.pressInsertCoinButton(this);
    }

    // Delegates the action of inserting a coin to the current state.
    public void insertCoin(Coin coin) throws Exception {
        vendingMachineState.insertCoin(this, coin);
    }

    // Delegates the action of pressing the select product button to the current state.
    public void pressSelectProductButton() throws Exception {
        vendingMachineState.pressSelectProductButton(this);
    }

    // Delegates the action of choosing a product to the current state.
    public void chooseProduct(int codeNumber) throws Exception {
        vendingMachineState.chooseProduct(this, codeNumber);
    }

    // Getter for current state. Used for state transitions and querying.
    public State getVendingMachineState() { return vendingMachineState; }
    // Setter for current state. Used to change the machine's behavior.
    public void setVendingMachineState(State newState) { this.vendingMachineState = newState; }
    // Getter for inventory. Used to access and manage items.
    public Inventory getInventory() { return inventory; }
    // Getter for coin list. Used to access coins inserted by the user.
    public List<Coin> getCoinList() { return coinList; }
}
