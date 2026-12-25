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

**3.2.1 Using @Autowired to inject the values through the class fields**  
only used as examples, proof of concepts and for testing purposes.

> ℹ note that, in this version:  
> both [`Person`](src/main/java/com/example/bsx/model/Person.java) and [`Parrot`](src/main/java/com/example/bsx/model/Parrot.java) are now `@Component` (stereotype) annotated.  
> thus [config](src/main/java/com/example/bsx/config/ProjectConfig.java) class is empty.
> they also have their private field 'name' initialized.  
> this is so that spring can inject a meaningful value  
> (instead of null due to empty config class).  
> the private field `parrot` is `@Autowired` annotated (field annotation).  
> running [main](src/main/java/com/example/bsx/Main.java) still shows "Koko"

> this approach is undesired in production code because:
❌ can't have final fields  
can't compile cause final fields have to be initialized.  
which defeats the purpose of dependency injection.  
❌ more difficult to manage value at initialization  
❌ unmaintainable and untestable
