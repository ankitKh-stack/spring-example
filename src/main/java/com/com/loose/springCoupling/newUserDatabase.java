package com.com.loose.springCoupling;

public class newUserDatabase implements userDataProvider {

    @Override
    public String getUserDetails() {
        return "User Details from New Database";
    }

    @Override
    public String getUserName(){
        return "Pravesh";
    }




}
