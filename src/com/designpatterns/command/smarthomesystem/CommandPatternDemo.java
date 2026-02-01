package com.designpatterns.command.smarthomesystem;

public class CommandPatternDemo {
    public static void main(String[] args) {
        // Create receivers
        AirConditioner ac = new AirConditioner();
        Light light = new Light();

        // Create invoker
        RemoteControl remote = new RemoteControl();

        System.out.println("=== Testing Light Commands ===");
        // Turn on Light
        remote.setCommand(new LightOnCommand(light));
        remote.pressButton(); // Light turns on

        // Turn off Light
        remote.setCommand(new LightOffCommand(light));
        remote.pressButton(); // Light turns off

        // Undo - Light turns back on
        remote.pressUndo();

        System.out.println("\n=== Testing AC Commands ===");
        // Turn on AC
        remote.setCommand(new TurnACOnCommand(ac));
        remote.pressButton(); // AC turns on

        // Set temperature
        remote.setCommand(new SetTemperatureCommand(ac, 25));
        remote.pressButton(); // Temperature set to 25

        // Set temperature again
        remote.setCommand(new SetTemperatureCommand(ac, 18));
        remote.pressButton(); // Temperature set to 18

        System.out.println("\n=== Testing Undo ===");
        // Undo last operation
        remote.pressUndo(); // Temperature reverted to 25
        remote.pressUndo(); // Temperature reverted to 20
        remote.pressUndo(); // AC turned off
    }
}
