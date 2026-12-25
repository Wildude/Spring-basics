package com.example.bsx.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component 
public class Person {

    private String name = "Ella";

    private final Parrot parrot;

    // constructor auto-wiring
    
    // this is the default
    // which is why you see 
    // warnings that say "unnecessary ..."
    @Autowired 
    public Person(Parrot parrot){
        this.parrot = parrot;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
    
    public void setParrot(Parrot parrot) {
        //this.parrot = parrot;
    }

    public Parrot getParrot() {
        return this.parrot;
    }
}
