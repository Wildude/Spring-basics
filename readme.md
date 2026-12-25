# Spring Basics learning

## U2: Spring context, defining beans

### adding new beans to the spring context using stereotype annotations  

> steps: 

1. create a [java class](src/main/java/com/example/bsx/model/Parrot.java) whose object will be the bean.   
and annotate it as `@Component`.

2. create a [config file](src/main/java/com/example/bsx/config/ProjectConfig.java) with `@Configuration` annotation. 
annotate it with   
`@ComponentScan(basePackages = "com.example.bsx.model")`

3. in a [main class](src/main/java/com/example/bsx/Main.java), refer to the [config class](src/main/java/com/example/bsx/config/ProjectConfig.java) when you create the spring context variable.

> ℹ in this version you only added a bean of type Parrot:  
> ! note that: this time:  
> running [main](src/main/java/com/example/bsx/Main.java) shows parrot name as 'lori'  
> (since there's we used `@PostConstruct` method defined in Parrot class)  
> remember that `@PostConstruct` is part of Java EE  
> it's used to instruct on what to do after construction of a class instance.  
> (analogous to `@PreDestroy`)
