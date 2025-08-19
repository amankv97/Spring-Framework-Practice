package com.ioc.coupling;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class CouplingMainIOC {
    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext
                ("applicationLooseCouplingExample.xml");

        UserManager userManagerWithDB = (UserManager) context.getBean("userManagerWithUserDatabase");
        System.out.println(userManagerWithDB.getUserInfo());

        UserManager userManagerWithNewDB = (UserManager) context.getBean("userManagerWithNewDatabase");
        System.out.println(userManagerWithNewDB.getUserInfo());

        UserManager userManagerWebService = (UserManager) context.getBean("userManagerWithWebService");
        System.out.println(userManagerWebService.getUserInfo());

    }
}
