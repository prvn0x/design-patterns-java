package com.designpatterns.mediator.chatapplicationsystem;

public interface ChatMediator {
    void sendMessage(String message, User user);
    void sendPrivateMessage(String message, User sender, User receiver);
    void addUser(User user);
    void removeUser(User user);
}
