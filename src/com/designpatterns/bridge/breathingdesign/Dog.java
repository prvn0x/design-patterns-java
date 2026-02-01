package com.designpatterns.bridge.breathingdesign;

public class Dog extends LivingThing{
    public Dog(BreatheImplementer breatheImplementer) {
        super(breatheImplementer);
    }
}
