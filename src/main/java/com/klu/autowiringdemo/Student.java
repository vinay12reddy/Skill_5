package com.klu.autowiringdemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id;
    private String name;
    private String gender;
    private Certification certification;

    @Autowired
    public Student(Certification certification) {
        this.id = 1;
        this.name = "Likhitha";
        this.gender = "Female";
        this.certification = certification;
    }

    @Override
    public String toString() {
        return "Student Details:\n" +
                "Student ID: " + id +
                "\nName: " + name +
                "\nGender: " + gender +
                "\n\n" + certification;
    }
}