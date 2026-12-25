package com.example.bsx;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.bsx.config.ProjectConfig;

import com.example.bsx.model.Parrot;

public class Main {
    public static void main(String[] args){
        // creates an instance of spring context
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        // now we used stereotype annotations
        // thus parrot bean is added as a @component bean
        Parrot p = context.getBean(Parrot.class);

        System.out.println(" Parrot bean1: " + p.getName());
        
        context.close();
    }
}
