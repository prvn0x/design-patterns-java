package com.designpatterns.mediator.chatapplicationsystem;

public class ChatApplicationDemo {
    public static void main(String[] args) {
        // Create chat mediator
        ChatMediator chatRoom = new ChatRoom();

        // Create users - they automatically join the chat room
        User alice = new RegularUser("Alice", chatRoom);
        User bob = new RegularUser("Bob", chatRoom);
        User charlie = new RegularUser("Charlie", chatRoom);

        System.out.println("\n=== Broadcasting Messages ===");
        // Users send broadcast messages
        alice.sendMessage("Hello everyone!");
        bob.sendMessage("Hi Alice!");

        System.out.println("\n=== Private Messages ===");
        // Send private message
        chatRoom.sendPrivateMessage("How are you?", alice, bob);

        System.out.println("\n=== User Leaving ===");
        // Remove a user
        chatRoom.removeUser(charlie);

        System.out.println("\n=== Messages After User Left ===");
        // Send message after charlie left
        alice.sendMessage("Charlie left the chat");
    }
}
