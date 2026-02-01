package com.designpatterns.state.vendingmachine;

// IdleState represents the initial or reset state of the vending machine.
public class IdleState implements State {
    // Constructor prints current state.
    public IdleState() {
        System.out.println("Currently vending machine is in idle state");
    }

    // Allows transition to HasMoneyState when coin button is pressed.
    @Override
    public void pressInsertCoinButton(VendingMachine machine) {
        machine.setVendingMachineState(new HasMoneyState());
    }

    // No change to return in idle state.
    @Override
    public int getChange(int returnChangeMoney) throws Exception {
        return 0;
    }

    // Notifies user that machine is idle when coin is inserted.
    @Override
    public void insertCoin(VendingMachine machine, Coin coin) throws Exception {
        System.out.println("Currently vending machine is in idle state");
    }

    // Notifies user that machine is idle when select product button is pressed.
    @Override
    public void pressSelectProductButton(VendingMachine machine) throws Exception {
        System.out.println("Currently vending machine is in idle state");
    }

    // Notifies user that machine is idle when product is chosen.
    @Override
    public void chooseProduct(VendingMachine machine, int codeNumber) throws Exception {
        System.out.println("Currently vending machine is in idle state");
    }

    // No refund in idle state.
    @Override
    public int refund(VendingMachine machine) throws Exception {
        System.out.println("Currently vending machine is in idle state");
        return 0;
    }

    // Notifies user that machine is idle when trying to dispense product.
    @Override
    public void dispenseProduct(VendingMachine machine, int codeNumber) throws Exception {
        System.out.println("Currently vending machine is in idle state");
    }

    // Notifies user that machine is idle when updating inventory.
    @Override
    public void updateInventory(VendingMachine machine, Item item, int codeNumber) throws Exception {
        System.out.println("Currently vending machine is in idle state");
    }
}
