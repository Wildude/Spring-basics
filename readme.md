# Spring Basics learning

## U6: Using aspects with Spring AOP

**aspects** are a way in which spring intercepts method calls and possibly alters their execution.

**6.2.4 Other advice annotations**  
`@Around` - most flexibility (before, after and instead of)  
the rest calls aspect:
`@Before` - before pointcut.  
`@After` - after pointcut.  
(whether successful or exception thrown)  
`@AfterReturning` - only after successful return of pointcut.  
(provides the return value as parameter to aspect method)  
`@AfterThrowing` - only after exception thrown by pointcut.  
(provides exception instance as a parameter to aspect method)

> the [aspect class](src/main/java/com/example/bsx/aspect/LoggingAspect.java),`LoggingAspect`'s `log()` method uses a different advice.  
> the `@ToLog` custom annotation is defined in a [class](src/main/java/com/example/bsx/annotation/ToLog.java) in the `annotation` package.  
> the `@AfterReturning` advice on `@ToLog` custom annotation.  
