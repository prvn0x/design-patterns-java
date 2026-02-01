package com.designpatterns.state.vendingmachine;

public interface State {
    void pressInsertCoinButton(VendingMachine machine) throws Exception;
    void insertCoin(VendingMachine machine, Coin coin) throws Exception;
    void pressSelectProductButton(VendingMachine machine) throws Exception;
    void chooseProduct(VendingMachine machine, int codeNumber) throws Exception;
    int getChange(int returnChangeMoney) throws Exception;
    int refund(VendingMachine machine) throws Exception;
    void dispenseProduct(VendingMachine machine, int codeNumber) throws Exception;
    void updateInventory(VendingMachine machine, Item item, int codeNumber) throws Exception;
}
