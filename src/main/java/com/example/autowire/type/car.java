package com.example.autowire.type;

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
