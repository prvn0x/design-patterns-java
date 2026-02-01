package com.designpatterns.bridge.breathingdesign;

public class Main {

    public static void main(String[] args) {
        LivingThing dog = new Dog(new LandBreathe());
        dog.performBreathe();

        LivingThing fish = new Fish(new WaterBreathe());
        fish.performBreathe();

        LivingThing tree = new Tree(new TreeBreathe());
        tree.performBreathe();
    }
}
