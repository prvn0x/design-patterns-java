package com.designpatterns.command.smarthomesystem;

public class TurnACOnCommand implements ICommand {
    private AirConditioner ac;

    public TurnACOnCommand(AirConditioner ac) {
        this.ac = ac;
    }

    @Override
    public void execute() {
        ac.turnOn();
    }

    @Override
    public void undo() {
        ac.turnOff(); // Reverse operation
    }
}
