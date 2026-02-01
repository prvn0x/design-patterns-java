package com.designpatterns.builder.studentbuilder;

import java.util.Arrays;

public class EngineeringStudentBuilder extends StudentBuilder{

    @Override
    public StudentBuilder setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
        return this;
    }

    @Override
    public StudentBuilder setAge(int age) {
        this.age = age;
        return this;
    }

    @Override
    public StudentBuilder setName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public StudentBuilder setSubjects() {
        this.subjects = Arrays.asList("DSA", "OS", "Computer Architecture");
        return this;
    }

    @Override
    public Student build() {
        return new Student(this); // Return final object
    }

}
