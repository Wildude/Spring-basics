# Spring Basics learning

## U6: Using aspects with Spring AOP

**aspects** are a way in which spring intercepts method calls and possibly alters their execution.

**6.2.3 Intercepting annotated methods**  

> steps:  
1. Define a custom annotation and make it runtime-accessible.
```
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface ToLog {
}
```
2. Use a different AspectJ point cut expression for the aspect method.
```
@Aspect
public class LoggingAspect {
    @Around("@annotation(ToLog)")
    public Object log(ProceedingJoinPoint jp) {
        // Omitted code
    }
}
```
see [CommentService](src/main/java/com/example/bsx/service/CommentService.java) and [main](src/main/java/com/example/bsx/Main.java) classes.  

> ℹ note that, for this version:   
> the [aspect class](src/main/java/com/example/bsx/aspect/LoggingAspect.java),`LoggingAspect`'s `log()` method uses a different advice.  
> the `@ToLog` custom annotation is defined in a [class](src/main/java/com/example/bsx/annotation/ToLog.java) in the `annotation` package.  
> [CommentService](src/main/java/com/example/bsx/service/CommentService.java) class now has a `deleteComment()` method which is annotated by `ToLog` to be intercepted.  
> [main](src/main/java/com/example/bsx/Main.java) class is also modified to view changes.
