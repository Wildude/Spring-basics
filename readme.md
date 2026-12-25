# Spring Basics learning

## U4: Spring context, using abstractions

**4.3 Focusing on object responsibilities with stereotype annotations**  

In this section, we use two more stereotype annotations: `@Service` and `@Repository`.  
Using `@Component` is generic and gives you
no detail about the responsibility of the object you’re implementing.  
However all three instruct spring to create the beans and add it to it's context.


> ℹ note that, in this version:  
> nothing changes but the `@Component` annotation into:  
> `@Service` for service classes and  
> `@Repository` for repository classes
