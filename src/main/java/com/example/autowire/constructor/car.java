package com.example.autowire.constructor;

public class car {

    Specifications specifications;


    public car(Specifications specifications) {
        this.specifications = specifications;
    }

//    public void setSpecifications(Specifications specifications) {
//        this.specifications = specifications;
//    }

    public void displayDetails()
    {
        System.out.println("Details: " + specifications.toString());
    }
}
