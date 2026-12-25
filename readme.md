# Spring Basics learning

## U6: Using aspects with Spring AOP

**aspects** are a way in which spring intercepts method calls and possibly alters their execution.

**6.2 Implementing aspects with Spring AOP**  
Scenario: suppose an app has many use cases in it's service classes, and you are required to store the time-started and ended for each use case execution.  
i.e logging such events.  
you should use aspects to decouple actual business logic (use case execution), from logging. 
 
**6.2.2 Altering intercepted method's parameters and the returned value**  
Using:  
- `Object[] joinPoint.getArgs()` for parameters.
- `String joinPoint.getSignature().getName()` for method name.
- `Object joinPoint.proceed()` for return value.

see [CommentService](src/main/java/com/example/bsx/service/CommentService.java) and [main](src/main/java/com/example/bsx/Main.java) classes.  


> ℹ note that, for this version:   
> the [aspect class](src/main/java/com/example/bsx/aspect/LoggingAspect.java),`LoggingAspect`'s `log()` method includes:  
> methodname, parameters and return value.  
> the [main](src/main/java/com/example/bsx/Main.java) class now has a logger. 
