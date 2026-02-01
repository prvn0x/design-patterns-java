package com.designpatterns.command.smarthomesystem;

public class SetTemperatureCommand implements ICommand {
    private AirConditioner ac;
    private int temperature;
    private int previousTemperature; // For undo

    public SetTemperatureCommand(AirConditioner ac, int temperature) {
        this.ac = ac;
        this.temperature = temperature;
    }

    @Override
    public void execute() {
        previousTemperature = ac.getTemperature(); // Store for undo
        ac.setTemperature(temperature);
    }

    @Override
    public void undo() {
        ac.setTemperature(previousTemperature); // Restore previous state
    }
}
