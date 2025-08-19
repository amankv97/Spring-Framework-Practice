package com.loose.coupling;

public class LooseCouplingMain {
    public static void main(String[] args) {

        UserDetailsInterface userDataProvider = new UserDatabase();
        UserManager userManagerWithDB = new UserManager(userDataProvider);
        System.out.println(userDataProvider.getUserDetails());

        UserDetailsInterface userNewDataProvider = new NewUserDatabse();
        UserManager userManagerWithNewDB = new UserManager(userDataProvider);
        System.out.println(userNewDataProvider.getUserDetails());

        UserDetailsInterface webServiceProvider = new WebServiceProvider();
        UserManager userManagerWebService = new UserManager(webServiceProvider);
        System.out.println(webServiceProvider.getUserDetails());

    }
}
