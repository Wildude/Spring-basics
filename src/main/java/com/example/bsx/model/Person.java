package com.example.bsx.model;

import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;

//@Component 
public class Person {

    private String name = "Ella";

    private Parrot parrot;

    public Person(
        @Qualifier ("parrot2") Parrot parrot2
    ){
        this.parrot = parrot2;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setParrot(Parrot parrot) {
        this.parrot = parrot;
    }

    public Parrot getParrot() {
        return this.parrot;
    }
}
