package com.tight.coupling;

public class userManager {

    private userDatabase db = new userDatabase();

    public String getUserInfo() {
        return db.getUserData();
    }
}
