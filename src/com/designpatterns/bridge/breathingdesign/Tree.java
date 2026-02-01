package com.designpatterns.bridge.breathingdesign;

public class Tree extends LivingThing{

    public Tree(BreatheImplementer breatheImplementer){
        super(breatheImplementer);
    }
}
