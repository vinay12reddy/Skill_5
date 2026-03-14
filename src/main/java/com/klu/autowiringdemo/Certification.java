package com.klu.autowiringdemo;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id;
    private String name;
    private String dateOfCompletion;

    public Certification() {
        this.id = 101;
        this.name = "Spring Core";
        this.dateOfCompletion = "03-03-2026";
    }

    @Override
    public String toString() {
        return "Certification Details:\n" +
                "Certification ID: " + id +
                "\nCertification Name: " + name +
                "\nDate Of Completion: " + dateOfCompletion;
    }}