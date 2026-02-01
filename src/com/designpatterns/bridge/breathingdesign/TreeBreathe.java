package com.designpatterns.bridge.breathingdesign;

public class TreeBreathe implements BreatheImplementer{
	@Override
	public void breathe() {
        System.out.println("Breathe through leaves: absorb CO2, release oxygen");
    }
}
