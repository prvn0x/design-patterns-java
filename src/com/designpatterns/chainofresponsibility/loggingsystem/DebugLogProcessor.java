package com.designpatterns.chainofresponsibility.loggingsystem;

public class DebugLogProcessor extends LogProcessor{
    DebugLogProcessor(LogProcessor nextProcessor) {
        super(nextProcessor);
    }

    @Override
    public void log(int logLevel, String message) {
        if(logLevel == DEBUG){
            System.out.println("DebugLogProcessor: "+ message);
        } else {
            super.log(logLevel, message);
        }
    }
}
