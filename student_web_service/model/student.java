package com.example.studentservice.model;

public class Student {
    private String id;
    private String name;
    private String program;
    private double gpa;

    public Student() {}

    public Student(String id, String name, String program, double gpa) {
        this.id = id;
        this.name = name;
        this.program = program;
        this.gpa = gpa;
    }

    // getters and setters
}