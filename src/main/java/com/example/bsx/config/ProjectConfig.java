package com.example.bsx.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import com.example.bsx.model.Parrot;


@Configuration 
public class ProjectConfig {
    @Bean 
    @Primary 
    Parrot parrot1() {
        Parrot peter = new Parrot();
        peter.setName("Peter");
        return peter;
    }    
    @Bean ("miki")
    Parrot parrot2(){
        Parrot p = new Parrot();
        p.setName("Miki");
        return p;
    }
    @Bean 
    Parrot parrot3(){
        Parrot p = new Parrot();
        p.setName("Kiki");
        return p;
    }
}
