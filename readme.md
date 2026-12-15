# Spring Basics learning
# P2: Implementation  

## U7: Understanding Spring boot and Spring MVC

**7.3 Implementing a web app with Spring MVC**    
to add a webpage to the app:
1. Write an [HTML document](src/main/resources/static/home.html)
2. Write a [Controller](src/main/java/com/example/bsx/controller/HelloController.java) with an <u>action</u> for the webpage created.

the following **dependency starter** tag is also added in the [pom.xml](pom.xml) file:
```
<!-- for Spring Web -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>
```

> ℹ note that, for this version:   
> the classes are:  
> [MainWeb](src/main/java/com/example/bsx/MainWeb.java) and [WebConfig](src/main/java/com/example/bsx/config/WebConfig.java)  
> Notice that the main class is now a `@SpringBootApplication` and explicitly `@Import`s the config class.  
