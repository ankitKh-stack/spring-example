package com.loose.coupling;

public class looseCouplingExample {

    static void main(String[] args) {
        userDataProvider userDatabaseP = new newUserDatabase();

        userManager userManager = new userManager(userDatabaseP);

        System.out.println(userManager.getUserName());

    }



}
