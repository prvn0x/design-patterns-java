package com.designpatterns.chainofresponsibility.loggingsystem;

abstract class LogProcessor {

    public static int INFO = 1;
    public static int DEBUG = 2;
    public static int ERROR = 3;

    LogProcessor nextProcessor;

    LogProcessor(LogProcessor nextProcessor){
        this.nextProcessor = nextProcessor;
    }

    public void log(int logLevel, String message) {
        if (this.nextProcessor != null) {
            this.nextProcessor.log(logLevel, message);
        }
    }
}
