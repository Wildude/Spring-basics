package com.example.bsx;

//import java.util.function.Supplier;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.bsx.config.ProjectConfig;

//import com.example.bsx.model.Parrot;
import com.example.bsx.model.Person;

public class Main {
    public static void main(String[] args){
        // creates an instance of spring context
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        
        Person person1 = context.getBean(Person.class);

        System.out.println(" Person1's name: " + person1.getName());
        System.out.println(" Person1's parrot: " + person1.getParrot());

        context.close();
    }
}
