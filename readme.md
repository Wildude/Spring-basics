# Spring Basics learning

## U2: Spring context, defining beans

### adding new beans to the spring context using `@Bean` annotation  

> steps: 

1. create a [config file](src/main/java/com/example/bsx/config/ProjectConfig.java) with `@Configuration` annotation. 
2. create a [java class](src/main/java/com/example/bsx/model/Parrot.java) whose object will be the bean. 
3. in the [config class](src/main/java/com/example/bsx/config/ProjectConfig.java) annotate `@Bean` to a method that will return the above java object
4. in a [main class](src/main/java/com/example/bsx/Main.java), refer to the [config class](src/main/java/com/example/bsx/config/ProjectConfig.java) when you create the spring context variable.

> ℹ in this version you added 3 beans of type:  
> Parrot, String and Integer
