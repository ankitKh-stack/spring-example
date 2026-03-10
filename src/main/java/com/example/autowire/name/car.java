package com.example.autowire.name;

public class car {

    Specifications specifications;

    public void setSpecifications(Specifications specifications) {
        this.specifications = specifications;
    }

    public void displayDetails()
    {
        System.out.println("Details: " + specifications.toString());
    }
}
