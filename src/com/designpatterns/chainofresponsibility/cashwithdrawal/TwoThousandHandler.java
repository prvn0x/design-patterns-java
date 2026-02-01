package com.designpatterns.chainofresponsibility.cashwithdrawal;

import java.util.logging.Handler;

public class TwoThousandHandler extends CurrencyHandler{

    TwoThousandHandler(){
        super(2000, new FiveHundredHandler());
    }
}
