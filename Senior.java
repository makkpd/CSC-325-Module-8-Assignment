package com.mycompany.csc325_oop_designreview_lab;

/**
 * Senior class inherits from Student
 */
public class Senior extends Student {

    private int credits;

    public Senior(String name, int age, int credits) {
        super(name, age, credits);

        if (credits < 85) {
            throw new IllegalArgumentException("Senior must have at least 85 credits.");
        }
        this.credits = credits;
    }

    @Override
    public String toString() {
        return "Senior -> " + super.toString() +
                ", Credits: " + credits;
    }
}