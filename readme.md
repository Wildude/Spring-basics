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

**3.2.2 Using @Autowired to inject the values through the constructor**  
most often used in production code.

> ℹ note that, in this version:  
> [`Person`](src/main/java/com/example/bsx/model/Person.java) class has set [`Parrot`](src/main/java/com/example/bsx/model/Parrot.java) field as 'final'.  
> this is cause constructor auto-wiring allows final fields.   
> however, this form of auto-wiring is the default spring goes for (when you have only one constructor in the class).  
> (which is why warnings like "unnecessary ...")  
> running [main](src/main/java/com/example/bsx/Main.java) still shows "Koko"

> this approach is most desired because:  
✅ can have final fields  
✅ easy to manage value at initialization  
✅ most maintainable and testable
