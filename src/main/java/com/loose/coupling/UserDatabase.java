package com.loose.coupling;

// A - MySQL, PostgreSQL
// B - Web Service, MongoDB

public class UserDatabase implements UserDetailsInterface {
    @Override
    public String getUserDetails() {
        return "User Details From Database";
    }
}
