package com.example.bsx.config;

//import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

//import com.example.bsx.model.Parrot;
//import com.example.bsx.model.Person;


@Configuration 
@ComponentScan (
    basePackages = {
    "com.example.bsx.aspect", 
    "com.example.bsx.proxy", 
    "com.example.bsx.repository",
    "com.example.bsx.service" 
})
@EnableAspectJAutoProxy 
public class ProjectConfig {

}
