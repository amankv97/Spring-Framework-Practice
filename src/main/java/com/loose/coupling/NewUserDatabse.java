package com.loose.coupling;

public class NewUserDatabse implements UserDetailsInterface{

    @Override
    public String getUserDetails() {
        return "New Database In Action";
    }
}
