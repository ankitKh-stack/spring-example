package com.com.loose.springCoupling;

public class userManager {

    private userDataProvider userDataProvider;

    public userManager(userDataProvider userDataProvider){
        this.userDataProvider = userDataProvider;
    }


    public String getUserDetails(){
        return userDataProvider.getUserDetails();
    }

    public String getUserName(){
        return userDataProvider.getUserName();
    }

}
