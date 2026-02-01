package com.designpatterns.prototype.studentmanagement;

import java.util.List;

public class Student implements Prototype{

    private int rollNumber;
    private String name;
    private int age;
    private String fatherName;
    private String motherName;
    private List<String> subjects;

    public Student(int rollNumber, String name, int age) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.age = age;
    }

    @Override
    public Student clone(){
        Student cloned = new Student(this.rollNumber, this.name, this.age);
        return cloned;
    }

    public void setName(String name) { this.name = name; }

    public void setAge(int age) { this.age = age; }

    public String getName() {
        return this.name;
    };
}
