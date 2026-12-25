package com.example.bsx.config;

import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Primary;

import com.example.bsx.model.Parrot;
import com.example.bsx.model.Person;


@Configuration 
//@ComponentScan (basePackages = "com.example.bsx.model")
public class ProjectConfig {
    @Bean 
    public Parrot parrot() {
        Parrot p = new Parrot();
        p.setName("Koko");
        return p;
    }
    @Bean 
    public Person person(Parrot parrot) {
        Person p = new Person();
        p.setName("Ella");
        // wiring by bean annotated -
        // method parameters
        p.setParrot(parrot);
        return p;
    }
}
