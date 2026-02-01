package com.designpatterns.command.smarthomesystem;

import java.util.Stack;

public class RemoteControl {
    private ICommand command;
    private Stack<ICommand> commandHistory = new Stack<>();

    public void setCommand(ICommand command) {
        this.command = command;
    }

    public void pressButton() {
        if (command != null) {
            command.execute();
            commandHistory.push(command); // Store for undo
        }
    }

    public void pressUndo() {
        if (!commandHistory.isEmpty()) {
            ICommand lastCommand = commandHistory.pop();
            lastCommand.undo();
        }
    }
}
