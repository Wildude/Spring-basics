# Spring Basics learning

## U4: Spring context, using abstractions

**4.2.1 Choosing what to auto-wire from multiple implementations of an abstraction**    
we can use the same annotations used before for injecting specific beans of the same type:  

- `@Qualifier` and `@Primary` annotations

> ℹ note that, in this version:  
> the second class that implements [`CommentNotificationProxy`](src/main/java/com/example/bsx/proxy/CommentNotificationProxy.java) interface is:  
> [`CommentPushNotificationProxy`](src/main/java/com/example/bsx/proxy/CommentPushNotificationProxy.java), and it's annotated as `@Primary`.  
> it's injected into [`AnotherService`](src/main/java/com/example/bsx/service/AnotherService.java).  
> [`EmailNotificationProxy`](src/main/java/com/example/bsx/proxy/EmailCommentNotificationProxy.java) has the `@Qualifier ("EMAIL")` annotated, and it's injected into [`CommentService`](src/main/java/com/example/bsx/service/CommentService.java)
