package com.designpatterns.adapter.weightmachine;

public class Main {

    public static void main(String[] args) {
        WeightMachine weightMachine = new WeightMachine();

        WeightMachineAdapter adapter = new WeightMachineAdapterImpl(weightMachine);
        double weightInKg = adapter.getWeightInKg();

        System.out.println("Weight in Kilograms: " + weightInKg);
    }
}
