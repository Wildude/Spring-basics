# Spring Basics learning

## U3: Spring context, wiring beans

In chapter 2, you learned to use the @Bean annotation to add beans in the Spring
context. In this chapter, we start by implementing a relationship between two beans
you’ll define in the configuration class by using the @Bean annotation. Here we discuss
two ways you can establish the relationships among beans:  
- Link the beans by directly calling the methods that create them (which we’ll
call wiring).  
- Enable Spring to provide us a value using a method parameter (which we’ll call
auto-wiring).

*⚠ This is the basis of dependency injection in spring.*

**Implementing relationships among beans defined in the configuration file**  
> we use `Person` "owns" `Parrot` relationship to implement "wiring".  
> both classes are added as a bean to the context  
> (using @Bean annotation in the config class)  

**Wiring beans by direct method call between the beans**

> ℹ note that in this version:  
> we used parrot() bean to wire into person() bean.  
> that's why [main](src/main/java/com/example/bsx/Main.java) gives us 'Koko' as "Person's parrot".




