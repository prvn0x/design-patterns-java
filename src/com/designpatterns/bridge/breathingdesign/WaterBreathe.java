package com.designpatterns.bridge.breathingdesign;

public class WaterBreathe implements BreatheImplementer{
	@Override
	public void breathe() {
        System.out.println("Breathe through gills: extract oxygen from water, exhale CO2");
    }
}
