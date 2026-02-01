package com.designpatterns.state.vendingmachine;

// Inventory manages the items available in the vending machine.
public class Inventory {
    ItemShelf[] inventory;

    // Initializes inventory with empty shelves.
    public Inventory(int itemCount) {
        inventory = new ItemShelf[itemCount];
        initialEmptyInventory();
    }

    // Fills inventory with empty ItemShelf objects.
    private void initialEmptyInventory() {
        for (int i = 0; i < inventory.length; i++) {
            inventory[i] = new ItemShelf(i);
        }
    }

    // Adds an item to a shelf if it's sold out.
    public void addItem(Item item, int codeNumber) throws Exception {
        if (inventory[codeNumber].soldOut) {
            inventory[codeNumber].setItem(item);
            inventory[codeNumber].setSoldOut(false);
        } else {
            throw new Exception("Already item present");
        }
    }

    // Retrieves an item from a shelf if available.
    public Item getItem(int codeNumber) throws Exception {
        if (inventory[codeNumber].soldOut) {
            throw new Exception("Item sold out");
        } else {
            return inventory[codeNumber].getItem();
        }
    }

    // Marks an item as sold out after dispensing.
    public void updateSoldOutItem(int codeNumber) {
        inventory[codeNumber].setSoldOut(true);
    }
}
