package com.designpatterns.state.vendingmachine;

// HasMoneyState handles logic when coins have been inserted but product not yet selected.
public class HasMoneyState implements State {
    // Constructor prints current state.
    public HasMoneyState() {
        System.out.println("Currently vending machine is in has money state");
    }

    // Prevents pressing insert coin button again.
    @Override
    public void pressInsertCoinButton(VendingMachine machine) throws Exception {
        throw new Exception("Already in money accepting state");
    }

    // Accepts coins and adds them to the machine's coin list.
    @Override
    public void insertCoin(VendingMachine machine, Coin coin) throws Exception {
        System.out.println("Accepted the coin");
        machine.getCoinList().add(coin);
    }

    // Allows transition to product selection state.
    @Override
    public void pressSelectProductButton(VendingMachine machine) throws Exception {
        machine.setVendingMachineState(new SelectionState());
    }

    // Prevents choosing product before pressing select product button.
    @Override
    public void chooseProduct(VendingMachine machine, int codeNumber) throws Exception {
        throw new Exception("Press select product button first");
    }

    // No change to return in this state.
    @Override
    public int getChange(int returnChangeMoney) throws Exception {
        throw new Exception("No change to return in has money state");
    }

    // Refunds all inserted coins and resets state to Idle.
    @Override
    public int refund(VendingMachine machine) throws Exception {
        System.out.println("Returned the full refund");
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
        throw new Exception("Select product first");
    }

    // Allows inventory update (admin feature).
    @Override
    public void updateInventory(VendingMachine machine, Item item, int codeNumber) throws Exception {
        machine.getInventory().addItem(item, codeNumber);
    }
}
