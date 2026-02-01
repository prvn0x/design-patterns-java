package com.designpatterns.state.vendingmachine;

// SelectionState handles logic when user is selecting a product.
public class SelectionState implements State {
    // Constructor prints current state.
    public SelectionState() {
        System.out.println("Currently vending machine is in selection state");
    }

    // Prevents pressing insert coin button again.
    @Override
    public void pressInsertCoinButton(VendingMachine machine) throws Exception {
        throw new Exception("Already inserted coin, select product");
    }

    // Prevents coin insertion in selection state.
    @Override
    public void insertCoin(VendingMachine machine, Coin coin) throws Exception {
        throw new Exception("Cannot insert coin in selection state");
    }

    // Prevents pressing select product button again.
    @Override
    public void pressSelectProductButton(VendingMachine machine) throws Exception {
        throw new Exception("Already in selection state");
    }

    // Handles product selection, checks payment, dispenses product or refunds.
    @Override
    public void chooseProduct(VendingMachine machine, int codeNumber) throws Exception {
        Item item = machine.getInventory().getItem(codeNumber);
        int paidByUser = 0;
        for (Coin coin : machine.getCoinList()) {
            paidByUser += coin.value;
        }

        if (paidByUser < item.price) {
            System.out.println("Insufficient amount, product cannot be dispensed");
            refund(machine);
        } else {
            if (paidByUser > item.price) {
                getChange(paidByUser - item.price);
            }
            machine.setVendingMachineState(new DispensingState(machine, codeNumber));
        }
    }

    // Returns change to user if overpaid.
    @Override
    public int getChange(int returnChangeMoney) throws Exception {
        System.out.println("Returned the change: " + returnChangeMoney);
        return returnChangeMoney;
    }

    // Refunds all coins and resets state to Idle.
    @Override
    public int refund(VendingMachine machine) throws Exception {
        System.out.println("Full refund");
        machine.setVendingMachineState(new IdleState());
        int refund = 0;
        for (Coin coin : machine.getCoinList()) {
            refund += coin.value;
        }
        machine.getCoinList().clear();
        return refund;
    }

    // Prevents dispensing product before selection.
    @Override
    public void dispenseProduct(VendingMachine machine, int codeNumber) throws Exception {
        throw new Exception("Choose product first");
    }

    // Allows inventory update (admin feature).
    @Override
    public void updateInventory(VendingMachine machine, Item item, int codeNumber) throws Exception {
        machine.getInventory().addItem(item, codeNumber);
    }
}
