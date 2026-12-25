package com.example.bsx.model;

//import org.springframework.stereotype.Component;

//import jakarta.annotation.PostConstruct;

//@Component 
public class Parrot {

    private String name;

    public void setName(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override 
    public String toString() {
        return "Parrot: " + name;
    }
}
