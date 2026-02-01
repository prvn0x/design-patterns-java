package com.designpatterns.chainofresponsibility.loggingsystem;

public class Main {

    public static void main(String[] args) {
        LogProcessor logProcessorChain = new InfoLogProcessor(
                new DebugLogProcessor(
                        new ErrorLogProcessor(null)
                )
        );

        logProcessorChain.log(LogProcessor.DEBUG, "This is a debug message.");
        logProcessorChain.log(LogProcessor.INFO, "This is an info message.");
        logProcessorChain.log(LogProcessor.ERROR, "This is an error message.");
        logProcessorChain.log(999, "This is an unknown level message.");
    }
}
