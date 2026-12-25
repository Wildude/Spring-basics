package com.example.bsx;

import java.util.function.Supplier;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.bsx.config.ProjectConfig;

import com.example.bsx.model.Parrot;
import com.example.bsx.model.Person;

public class Main {
    public static void main(String[] args){
        // creates an instance of spring context
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        
        Person person = context.getBean(Person.class);

        Parrot parrot = context.getBean(Parrot.class);

        System.out.println(" Person's name: " + person.getName());

        System.out.println(" Parrot's name: " + parrot.getName());

        System.out.println(" Person's parrot: " + person.getParrot());
        
        context.close();
    }
}
