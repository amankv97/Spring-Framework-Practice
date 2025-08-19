package com.ioc.coupling;

public class NewUserDatabase implements UserDetailsInterface {

    @Override
    public String getUserDetails() {
        return "New Database In Action";
    }
}
