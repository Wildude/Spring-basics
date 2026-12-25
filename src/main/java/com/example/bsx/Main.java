package com.example.bsx;

import java.util.function.Supplier;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.bsx.config.ProjectConfig;

import com.example.bsx.model.Parrot;

public class Main {
    public static void main(String[] args){
        // creates an instance of spring context
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        // now we used programmatical approach to add beans
        // thus parrot bean is added using 
        // registerBean() method of the context
        Parrot x = new Parrot();
        x.setName("keke");

        Supplier<Parrot> parrotSupplier = () -> x;

        context.registerBean("parrot1", Parrot.class, parrotSupplier, bc -> bc.setPrimary(true));

        Parrot p = context.getBean(Parrot.class);

        System.out.println(" Parrot bean1: " + p.getName());
        
        context.close();
    }
}
