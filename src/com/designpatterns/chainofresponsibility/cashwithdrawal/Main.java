package com.designpatterns.chainofresponsibility.cashwithdrawal;

public class Main {

    public static void main(String[] args) {
        CurrencyHandler currencyHandler = new TwoThousandHandler();
        currencyHandler.handleRequest(2800);
    }
}
