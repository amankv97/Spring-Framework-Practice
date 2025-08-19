package com.ioc.coupling;

public class UserManager {
    private UserDetailsInterface userDetailsInterface;

    public UserManager(UserDetailsInterface userDetailsInterface) {
        this.userDetailsInterface = userDetailsInterface;
    }

    public String getUserInfo(){
        return userDetailsInterface.getUserDetails();
    }
}
