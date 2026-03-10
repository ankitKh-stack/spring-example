package com.tight.coupling;

public class tightCouplingExample {

    static void main(String[] args) {
        userManager um = new userManager();

        System.out.println(um.getUserInfo());
    }

}
