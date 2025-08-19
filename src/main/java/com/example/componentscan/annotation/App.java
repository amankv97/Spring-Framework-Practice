package com.example.componentscan.annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        // Here is the magic with the annotation that provide rid off xml configuration
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfiguration.class);
        Employee employee = context.getBean("employee", Employee.class);
        System.out.println(employee.toString());
    }
}
