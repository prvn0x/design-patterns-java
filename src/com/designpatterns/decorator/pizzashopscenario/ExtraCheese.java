package com.designpatterns.decorator.pizzashopscenario;

public class ExtraCheese extends ToppingsDecorator {

    BasePizza basePizza;

    ExtraCheese(BasePizza basePizza) {
        this.basePizza = basePizza;
    }

    @Override
    int cost() {
        return this.basePizza.cost() + 50;
    }
}
