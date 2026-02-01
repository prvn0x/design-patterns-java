package com.designpatterns.adapter.weightmachine;

public class WeightMachineAdapterImpl implements WeightMachineAdapter{

    private WeightMachine weightMachine;

    public WeightMachineAdapterImpl(WeightMachine weightMachine) {
        this.weightMachine = weightMachine;
    }

    @Override
    public double getWeightInKg() {
        WeightMachine weightMachine = new WeightMachine();
        double weightInPounds = weightMachine.getWeightInPounds();
        return weightInPounds * 0.453592; // Convert pounds to kilograms
    }
}
