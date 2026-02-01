package com.designpatterns.mediator.chatapplicationsystem;

public class RegularUser extends User {
    public RegularUser(String name, ChatMediator mediator) {
        super(name, mediator);
        mediator.addUser(this);
    }

    @Override
    public void sendMessage(String message) {
        mediator.sendMessage(message, this);
    }

    @Override
    public void receiveMessage(String message, String senderName) {
        System.out.println(name + " received: [" + senderName + "] " + message);
    }
}
