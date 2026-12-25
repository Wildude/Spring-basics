package com.example.bsx.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.bsx.model.Parrot;


@Configuration 
public class ProjectConfig {
    @Bean 
    Parrot parrot() {
        Parrot peter = new Parrot();
        peter.setName("Peter");
        return peter;
    }    
    @Bean 
    String hello(){
        return "Hello";
    }
    @Bean 
    Integer ten() {
        return 10;
    }
}
