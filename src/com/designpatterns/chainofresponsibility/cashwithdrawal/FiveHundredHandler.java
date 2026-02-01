package com.designpatterns.chainofresponsibility.cashwithdrawal;

public class FiveHundredHandler extends CurrencyHandler{

    FiveHundredHandler(){
        super(500, new HundredHandler());
    }
}
