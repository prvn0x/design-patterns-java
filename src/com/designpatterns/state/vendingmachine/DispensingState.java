package com.designpatterns.state.vendingmachine;

// DispensingState handles the logic when the vending machine is dispensing a product.
// It restricts user actions until dispensing is complete.
public class DispensingState implements State {
    // Constructor triggers product dispensing as soon as state is entered.
    public DispensingState(VendingMachine machine, int codeNumber) throws Exception {
        System.out.println("Currently vending machine is in dispensing state");
        dispenseProduct(machine, codeNumber);
    }

    // Prevents inserting coins during dispensing.
    @Override
    public void pressInsertCoinButton(VendingMachine machine) throws Exception {
        throw new Exception("Dispensing in progress");
    }

    // Prevents coin insertion during dispensing.
    @Override
    public void insertCoin(VendingMachine machine, Coin coin) throws Exception {
        throw new Exception("Dispensing in progress");
    }

    // Prevents product selection during dispensing.
    @Override
    public void pressSelectProductButton(VendingMachine machine) throws Exception {
        throw new Exception("Dispensing in progress");
    }

    // Prevents choosing product during dispensing.
    @Override
    public void chooseProduct(VendingMachine machine, int codeNumber) throws Exception {
        throw new Exception("Dispensing in progress");
    }

    // Prevents change return during dispensing.
    @Override
    public int getChange(int returnChangeMoney) throws Exception {
        throw new Exception("Dispensing in progress");
    }

    // Prevents refund during dispensing.
    @Override
    public int refund(VendingMachine machine) throws Exception {
        throw new Exception("Dispensing in progress");
    }

    // Dispenses the product, updates inventory, clears coins, and sets state to Idle.
    @Override
    public void dispenseProduct(VendingMachine machine, int codeNumber) throws Exception {
        System.out.println("Product has been dispensed");
        machine.getInventory().updateSoldOutItem(codeNumber);
        machine.getCoinList().clear();
        machine.setVendingMachineState(new IdleState());
    }

    // Prevents inventory update during dispensing.
    @Override
    public void updateInventory(VendingMachine machine, Item item, int codeNumber) throws Exception {
        throw new Exception("Dispensing in progress");
    }
}
