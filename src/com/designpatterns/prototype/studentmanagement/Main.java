package com.designpatterns.prototype.studentmanagement;

public class Main {

    public static void main(String[] args) {
        Student original = new Student(123, "John", 20);

        System.out.println("Original name: " + original.getName());

        Student cloned = original.clone();

        System.out.println("Cloned name before change: " + cloned.getName());

        cloned.setName("Doe");

        System.out.println("cloned name after cloned change: " + cloned.getName());

    }
}
