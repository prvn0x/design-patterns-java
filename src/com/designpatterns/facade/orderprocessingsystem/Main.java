package com.designpatterns.facade.orderprocessingsystem;

public class Main {

    public static void main(String[] args) {
        OrderFacade orderFacade = new OrderFacade();
        orderFacade.processOrder(12345, 250);
    }
}
