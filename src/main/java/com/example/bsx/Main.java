package com.example.bsx;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.bsx.config.ProjectConfig;

import com.example.bsx.model.Parrot;

public class Main {
    public static void main(String[] args){
        // creates an instance of spring context
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);

        Parrot p = context.getBean(Parrot.class);
        String s = context.getBean(String.class);
        Integer i = context.getBean(Integer.class);

        System.out.println(" Parrot bean is " + p.getName());
        System.out.println(" String bean is " + s);
        System.out.println(" Integer bean is " + i);

        context.close();
    }
}
