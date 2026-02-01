package com.designpatterns.state.vendingmachine;

// Main class demonstrates usage of the vending machine with state transitions.
public class Main {
    public static void main(String[] args) {
        try {
            // Create vending machine and add items to inventory.
            VendingMachine machine = new VendingMachine();

            machine.getInventory().addItem(new Item(ItemType.COKE, 25), 0);
            machine.getInventory().addItem(new Item(ItemType.PEPSI, 35), 1);
            machine.getInventory().addItem(new Item(ItemType.SODA, 45), 2);

            // Simulate user actions: insert coins, select product, and get refund.
            machine.pressInsertCoinButton();

            machine.insertCoin(Coin.QUARTER);
            machine.insertCoin(Coin.DIME);

            machine.pressSelectProductButton();

            machine.chooseProduct(1);

            try {
                System.out.println("Refunded amount: " + machine.getVendingMachineState().refund(machine));
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
