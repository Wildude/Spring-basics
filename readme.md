# Spring Basics learning

## U6: Using aspects with Spring AOP

**aspects** are a way in which spring intercepts method calls and possibly alters their execution.

**6.1 How do aspects work in Spring?**  
an aspect is a piece of logic spring executes when methods are called.  
when defining aspects we define:
- code to be executed, called **aspect**
- when to execute aspect (before, after or instead of method call), called **advice**
- which methods are intercepted, called **pointcut**  

the event triggering aspect execution is called **joinpoint** (which in spring is a method call).  
the bean declaring the intercepted method is called **target object**  
such beans references aren't directly given to from the context, instead a **proxy object** that calls the aspect is given (works same with .getBean() or DI).  
this approach is called **weaving**.  
the proxy object manages each call to the pointcut and applies the aspect.

**6.2 Implementing aspects with Spring AOP**  
Scenario: suppose an app has many use cases in it's service classes, and you are required to store the time-started and ended for each use case execution.  
i.e logging such events.  
you should use aspects to decouple actual business logic (use case execution), from logging.  
**6.2.1 Implementing a simple aspect**  
use a logging framework like `Log4j`, `Logback` or `Java logging API`.  
in this case, we used `Java logging API` (JDK).  
see [CommentService](src/main/java/com/example/bsx/service/CommentService.java) and [main](src/main/java/com/example/bsx/Main.java) classes.  
see that right now no aspects are used.
