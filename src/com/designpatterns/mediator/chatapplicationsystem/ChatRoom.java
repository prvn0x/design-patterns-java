package com.designpatterns.mediator.chatapplicationsystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChatRoom implements ChatMediator {
    private List<User> users = new ArrayList<>();
    private Map<String, List<String>> messageHistory = new HashMap<>();

    @Override
    public void addUser(User user) {
        users.add(user);
        System.out.println(user.getName() + " joined the chat");
    }

    @Override
    public void removeUser(User user) {
        users.remove(user);
        System.out.println(user.getName() + " left the chat");
    }

    @Override
    public void sendMessage(String message, User sender) {
        // Store message history
        messageHistory.computeIfAbsent(sender.getName(), k -> new ArrayList<>()).add(message);

        // Send to all users except sender
        for (User user : users) {
            if (!user.equals(sender)) {
                user.receiveMessage(message, sender.getName());
            }
        }
    }

    @Override
    public void sendPrivateMessage(String message, User sender, User receiver) {
        if (users.contains(receiver)) {
            receiver.receiveMessage("[PRIVATE] " + message, sender.getName());
        }
    }
}
