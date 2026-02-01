package com.designpatterns.chainofresponsibility.loggingsystem;

public class ErrorLogProcessor extends  LogProcessor{
    ErrorLogProcessor(LogProcessor nextProcessor) {
        super(nextProcessor);
    }

    @Override
    public void log(int logLevel, String message) {
        if(logLevel == ERROR){
            System.out.println("ErrorLogProcessor: "+ message);
        } else {
            super.log(logLevel, message);
        }
    }
}
