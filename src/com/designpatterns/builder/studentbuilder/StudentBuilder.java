package com.designpatterns.builder.studentbuilder;

import java.util.List;

abstract class StudentBuilder {

    int rollNumber;
    int age;
    String name;
    String fatherName;
    String motherName;
    List<String> subjects;

    public abstract StudentBuilder setRollNumber(int rollNumber);
    public abstract StudentBuilder setAge(int age);
    public abstract StudentBuilder setName(String name);
    public abstract StudentBuilder setSubjects();
    public abstract Student build();

}
