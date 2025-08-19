package com.example.autowire.bytype;

public class Car {

    private Specification specification;

    public void setSpecification(Specification specification) {
        //System.out.println("Testing By Name");
        this.specification = specification;
    }

    public void displayDetails(){
        System.out.println("Car Details: " + specification.toString());
    }
}
