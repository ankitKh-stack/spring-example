package com.example.autowire.name2;

public class SpecificationsP1 implements IphoneSpecRequirement {

    private String Brand;
    private String Model;

    @Override
    public void setBrand(String brand) {
        this.Brand = brand;
    }

    @Override
    public String getBrand() {
         return Brand;
    }


    @Override
    public void setModel(String model) {
        this.Model = model;
    }

    @Override
    public String getModel() {
        return Model;
    }


    @Override
    public String toString() {
        return " SpecificationsP1{" +
                "Brand='" + Brand + '\'' +
                ", Model='" + Model + '\'' +
                '}';
    }
}


