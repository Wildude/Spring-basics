# Spring Basics learning

## U6: Using aspects with Spring AOP

**aspects** are a way in which spring intercepts method calls and possibly alters their execution.

**6.3 The aspect execution chain**  
Aspect executions are **sequential**, however spring doesn't guarantee execution order.  
for custom execution order, use: `@Order`  
with ordinal number as parameter.  
(the lesser, the earlier)
(if equal, any/random)

see [CommentService](src/main/java/com/example/bsx/service/CommentService.java) and [main](src/main/java/com/example/bsx/Main.java) classes.  

> ℹ note that, for this version:   
> the aspect classes are:  
> [logging aspect class](src/main/java/com/example/bsx/aspect/LoggingAspect.java),`LoggingAspect` with `log()` aspect method.  
> [security aspect class](src/main/java/com/example/bsx/aspect/SecurityAspect.java),`SecurityAspect` with `secure()` aspect method.  
> both use `@ToLog` custom annotation on their advices.  
> no custom execution order provided, thus order is random.  
> [CommentService](src/main/java/com/example/bsx/service/CommentService.java) class is changed to make `publishComment()` the pointcut.   
> [main](src/main/java/com/example/bsx/Main.java) class is changed as well.  
