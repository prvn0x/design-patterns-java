package com.designpatterns.decorator.pizzashopscenario;

public class Main {

    public static void main(String[] args) {
        BasePizza basePizza = new Margherita();

        System.out.println("Current Price of your Pizza is:");
        System.out.println(basePizza.cost());

        ToppingsDecorator toppingsDecorator = new ExtraCheese(basePizza);

        System.out.println("After Adding ExtraCheese:");
        System.out.println(toppingsDecorator.cost());

        ToppingsDecorator toppingsDecorator1 = new Mushroom(basePizza);

        System.out.println("After Adding Mushroom:");
        System.out.println(toppingsDecorator1.cost());
    }
}
