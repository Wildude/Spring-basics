package com.example.bsx;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.bsx.config.ProjectConfig;

import com.example.bsx.model.Parrot;

public class Main {
    public static void main(String[] args){
        // creates an instance of spring context
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        // specifying bean name is now optional
        // (due to @Primary used on one of the beans)
        Parrot p = context.getBean(Parrot.class);
        // second parrot bean (parrot2) is named "miki"
        // using "parrot2" will cause an exception
        Parrot p2 = context.getBean("miki", Parrot.class);
        Parrot p3 = context.getBean("parrot3", Parrot.class);

        System.out.println(" Parrot bean1: " + p.getName());
        System.out.println(" Parrot bean2: " + p2.getName());
        System.out.println(" Parrot bean3: " + p3.getName());
        
        context.close();
    }
}
