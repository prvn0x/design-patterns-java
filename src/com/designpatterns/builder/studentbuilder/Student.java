package com.designpatterns.builder.studentbuilder;

import java.util.List;

public class Student {

    private int rollNumber; // Mandatory
    private int age;        // Optional
    private String name;    // Optional
    private String fatherName; // Optional
    private String motherName; // Optional
    private List<String> subjects; // Optional

    public Student(StudentBuilder builder) {
        this.rollNumber = builder.rollNumber;
        this.age = builder.age;
        this.name = builder.name;
        this.fatherName = builder.fatherName;
        this.motherName = builder.motherName;
        this.subjects = builder.subjects;
    }

}
