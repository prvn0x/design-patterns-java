package com.designpatterns.bridge.breathingdesign;

abstract class LivingThing {

    protected BreatheImplementer breatheImplementer;

    public LivingThing(BreatheImplementer breatheImplementer) {
        this.breatheImplementer = breatheImplementer;
    }

    public void performBreathe(){
        breatheImplementer.breathe();
    }
}
