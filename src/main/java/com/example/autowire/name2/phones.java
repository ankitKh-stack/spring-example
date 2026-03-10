package com.example.autowire.name2;

public class phones {

    private IphoneSpecRequirement phone1;
    private IphoneSpecRequirement phone2;

    public void setPhone1(IphoneSpecRequirement phone1) {
        this.phone1 = phone1;
    }

    public void setPhone2(IphoneSpecRequirement phone2) {
        this.phone2 = phone2;
    }

    public void DisplayDetails() {
        System.out.println("Phone 1: " + phone1.toString());
        System.out.println("Phone 2: " + phone2.toString());
    }
}
