package com.designpatterns.nullobject.main;

public class Main {

    public static void main(String[] args) {

        VehicleFactory vehicleFactory = new VehicleFactory();

        Vehicle vehicle1 = vehicleFactory.createVehicle("Car");
        System.out.println("Vehicle Type: Car");
        System.out.println("Fuel Tank Capacity: " + vehicle1.getFuelTankCapacity());
        System.out.println("Seating Capacity: " + vehicle1.getSeatingCapacity());

        Vehicle vehicle2 = vehicleFactory.createVehicle("Bike");
        System.out.println("\nVehicle Type: Bike");
        System.out.println("Fuel Tank Capacity: " + vehicle2.getFuelTankCapacity());
        System.out.println("Seating Capacity: " + vehicle2.getSeatingCapacity());

        Vehicle vehicle3 = vehicleFactory.createVehicle("Truck");
        System.out.println("\nVehicle Type: Truck (Unknown)");
        System.out.println("Fuel Tank Capacity: " + vehicle3.getFuelTankCapacity());
        System.out.println("Seating Capacity: " + vehicle3.getSeatingCapacity());
    }
}
