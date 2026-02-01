package com.designpatterns.command.smarthomesystem;

public class AirConditioner {
    private boolean isOn = false;
    private int temperature = 20;

    public void turnOn() {
        isOn = true;
        System.out.println("AC is turned ON");
    }

    public void turnOff() {
        isOn = false;
        System.out.println("AC is turned OFF");
    }

    public void setTemperature(int temp) {
        this.temperature = temp;
        System.out.println("Temperature set to " + temp);
    }

    public boolean isOn() {
        return isOn;
    }

    public int getTemperature() {
        return temperature;
    }
}
