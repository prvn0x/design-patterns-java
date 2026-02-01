package com.designpatterns.command.smarthomesystem;

public class TurnACOffCommand implements ICommand {
    private AirConditioner ac;

    public TurnACOffCommand(AirConditioner ac) {
        this.ac = ac;
    }

    @Override
    public void execute() {
        ac.turnOff();
    }

    @Override
    public void undo() {
        ac.turnOn(); // Reverse operation
    }
}
