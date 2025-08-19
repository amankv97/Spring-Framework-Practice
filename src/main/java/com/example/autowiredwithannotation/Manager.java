package com.example.autowiredwithannotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Manager {
    @Autowired   // Field Injection
//    @Qualifier("employee") // Select specific beans from the multiple types of beans
    private Employee employee;

//    @Autowired  // Constructor Injection
//    public Manager(Employee employee) {
//        this.employee = employee;
//    }

    @Override
    public String toString() {
        return "Manager{" +
                "employee=" + employee +
                '}';
    }
}
