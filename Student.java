package com.mycompany.csc325_oop_designreview_lab;

public class Student extends Human {

    private String address;
    private double gpa;

    // Constructor (Polymorphism - overriding parent constructor usage)
    public Student(String name, int age) {
        super(name, (short) age);
    }

    // Overloaded constructor with credits (used by subclasses)
    public Student(String name, int age, int credits) {
        super(name, (short) age);
    }

    // Encapsulation (getter/setter)
    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    // Implement abstract methods (Polymorphism)
    @Override
    public String getAddress() {
        return address;
    }

    @Override
    public void setAddress(String address) {
        this.address = address;
    }

    // toString method
    @Override
    public String toString() {
        return "Student Name: " + getName() +
                ", Age: " + getAge() +
                ", GPA: " + gpa;
    }
}