package com.designpatterns.decorator.pizzashopscenario;

public class Mushroom extends ToppingsDecorator {

    BasePizza basePizza;

    Mushroom(BasePizza basePizza) {
        this.basePizza = basePizza;
    }

    @Override
    int cost() {
        return this.basePizza.cost() + 30;
    }
}
