package com.loose.coupling;

public class WebServiceProvider implements UserDetailsInterface{
    @Override
    public String getUserDetails() {
        return "WebService In Action";
    }
}
