package com.com.loose.springCoupling;

public class userDatabase implements userDataProvider {

   @Override
    public String getUserDetails(){
        return "User data from the database";
    }

    @Override
    public String getUserName(){
       return "Ankit";
    }

}
