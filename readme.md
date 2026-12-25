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

**3.2 Using the @Autowired annotation to inject beans**  
In this section, we discuss another approach used to create a link between beans in
the Spring context.  

when you can change the class for which you define the bean (when this class is not part of a dependency), Use the `@Autowired` annotation, to mark an object’s property where we want Spring to inject a value from the context.  
We mark this intention directly in the class that defines the object that needs the
dependency. 

This approach makes it easier to see the relationship between the two objects than the wiring.  
As you’ll see, there are three
ways we can use the `@Autowired` annotation:
- Injecting the value in the field of the class, which you usually find in examples
and proofs of concept
- Injecting the value through the constructor parameters of the class, approach
that you’ll use most often in real-world scenarios
- Injecting the value through the setter, which you’ll rarely use in production-ready code

**3.4 Choosing from multiple beans in the Spring Context**  

When Spring needs to inject a value into a
parameter or class field but has multiple beans of the same type to choose from. 

Depending on your implementation, you have the following cases:
1. The identifier of the parameter matches the name of one of the beans from the
context (which, remember, is the same as the name of the method annotated
with @Bean that returns its value).  
In this case, Spring will choose the bean for
which the name is the same as the parameter.
2. The identifier of the parameter doesn’t match any of the bean names from the
context. Then you have the following options:  

-- mark one of the beans as `@Primary`. In this case, Spring will select the primary bean
for injection.  

-- You can explicitly select a specific bean using the `@Qualifier` annotation. 

-- If none of the beans is primary and you don’t use `@Qualifier`, the app will
fail with an exception, complaining that the context contains more beans of
the same type and Spring doesn’t know which one to choose.

> ℹ note that, in this version:  
> we still have the first case.  
> i.e same named (as one of the beans) parameter used.

> except this time:

> we have the [config](src/main/java/com/example/bsx/config/ProjectConfig.java) class define only the `Parrot` beans as `@Bean`.  
> `Person` bean is stereotypically annotated (`@Component`).   
> also note that `Person`'s constructor parameter has the same name as `parrot2`, which is the bean name for 'miki'.   

> however this is not very reliable as it's:  
❌ less readable (less obvious).  
❌ easily refactorable and thus can be buggy if not addressed.  
> although it allows:   
✅ writing less code

