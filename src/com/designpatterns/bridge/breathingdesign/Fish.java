package com.designpatterns.bridge.breathingdesign;

public class Fish extends LivingThing{
    public Fish(BreatheImplementer breatheImplementer) {
        super(breatheImplementer);
    }
}
