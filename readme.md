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
 
> Steps to create aspect:
1. Enable aspect mechanism in your spring app by using:  
`@EnableAspectJAutoProxy` on your [config](src/main/java/com/example/bsx/config/ProjectConfig.java) class.
2. Use `@Aspect` on a class and add it's bean.  
You need to add the following tag in [pom.xml](pom.xml):  
```
<!-- for AOP -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-aspectj</artifactId>
</dependency>
```
you also need the following line of code in the [aspect class](src/main/java/com/example/bsx/aspect/LoggingAspect.java):  
```import org.aspectj.lang.annotation.Aspect;```   
3. Define a method that will implement the aspect and tell spring when and which methods to intercept using an advice annotation.  
advice annotation is in the following import statement (also includes `@Aspect`):   
```import org.aspectj.lang.annotation.*;```  
4. Implement aspect logic.  
! Note that `@Aspect` is not a stereotype annotation. thus you need to create and add the bean yourself (either with @Bean or @stereo), which in this case we used @stereo.  
(checkout the [config](src/main/java/com/example/bsx/config/ProjectConfig.java) class and the [aspect class](src/main/java/com/example/bsx/aspect/LoggingAspect.java))


> ℹ note that, for this version:   
> the [aspect class](src/main/java/com/example/bsx/aspect/LoggingAspect.java) is `LoggingAspect`.  
> the [target object](src/main/java/com/example/bsx/service/CommentService.java) is `CommentService`.  
> the [pointcut]() is `CommentService.publishComment()`.   
> the [aspect logic]() is `LoggingAspect.log()`.   
> the [advice]() is `@Around`.
