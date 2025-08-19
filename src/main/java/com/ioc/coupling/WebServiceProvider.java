package com.ioc.coupling;

public class WebServiceProvider implements UserDetailsInterface {
    @Override
    public String getUserDetails() {
        return "WebService In Action";
    }
}
