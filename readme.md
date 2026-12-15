# Spring Basics learning
# P2: Implementation  

## U8: Implementing Web apps with Spring Boot and Spring MVC

**8.1 Implementing web apps with dynamic view**  
We use a **template engine**, which is a dependency that allows to easily send data from <u>controller</u> to <u>view</u> and display it in a specific way.  
We use **Thymeleaf**, it's a group of simple HTML (Static) files.
the following dependency starter needs to be added:
```
<!-- for thymeleaf template engine -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-thymeleaf</artifactId>
</dependency>
```

1. Write an [HTML document](src/main/resources/templates/home.html)
2. Write a [Controller](src/main/java/com/example/bsx/controller/HelloController.java) with an <u>action</u> for the webpage created.

> ℹ note that, for this version:    
> the html file is different as it uses thymeleaf template engine.
> the controller class is also different as it now adds attribute to thymeleaf.
