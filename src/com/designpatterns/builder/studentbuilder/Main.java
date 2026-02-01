package com.designpatterns.builder.studentbuilder;

public class Main {

    public static void main(String[] args) {
        Student engineeringStudent = new EngineeringStudentBuilder()
                                        .setRollNumber(101)
                                        .setAge(20)
                                        .setName("Alice")
                                        .setSubjects()
                                        .build();

        System.out.println(engineeringStudent);
    }
}
