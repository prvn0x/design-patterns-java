package com.designpatterns.chainofresponsibility.loggingsystem;

public class InfoLogProcessor extends LogProcessor{

    InfoLogProcessor(LogProcessor nextProcessor) {
        super(nextProcessor);
    }

    @Override
    public void log(int logLevel, String message) {
        if(logLevel == INFO){
            System.out.println("InfoLogProcessor: "+ message);
        } else {
            super.log(logLevel, message);
        }
    }
}
