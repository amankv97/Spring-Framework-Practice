package com.tight.coupling;

public class UserManager {

    UserDataBase userDataBase = new UserDataBase();

    public String getUserInfo(){
        return userDataBase.getUserDetails();
    }

}
