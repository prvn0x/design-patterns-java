package com.designpatterns.chainofresponsibility.cashwithdrawal;

abstract class CurrencyHandler {

    protected CurrencyHandler nextHandler;
    protected int denomination;

    public CurrencyHandler(int denomination, CurrencyHandler nextHandler) {
        this.nextHandler = nextHandler;
        this.denomination = denomination;
    }

    public void handleRequest(int amount) {
        if (amount >= denomination) {
            int numNotes = amount / denomination;
            int remainder = amount % denomination;
            System.out.println("Dispensing " + numNotes + " notes of " + denomination);
            if (remainder != 0 && nextHandler != null) {
                nextHandler.handleRequest(remainder);
            }
        } else if (nextHandler != null) {
            nextHandler.handleRequest(amount);
        } else {
            System.out.println("Cannot dispense the amount: " + amount);
        }
    }
}
