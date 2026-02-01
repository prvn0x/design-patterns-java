package com.designpatterns.bridge.breathingdesign;

public class LandBreathe implements BreatheImplementer{
	@Override
	public void breathe() {
        System.out.println("Breathe through nose: inhale oxygen, exhale CO2");
    }
}
