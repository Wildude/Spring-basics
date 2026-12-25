# Spring Basics learning

## U4: Spring context, using abstractions

**4.2 Using dependency injection with abstractions**   
For our case, we use a [`CommentService`](src/main/java/com/example/bsx/service/CommentService.java) to `publishComment()` by __storing the comment__ in a repository and __notifying a proxy__ about it.  

responsibilities of [`CommentRepository`](src/main/java/com/example/bsx/repository/CommentRepository.java) and [`CommentNotificationProxy`](src/main/java/com/example/bsx/proxy/CommentNotificationProxy.java) need to be decoupled off of `CommentService` class.  

so `CommentService` can store comment via [`DBCommentRepository`](src/main/java/com/example/bsx/repository/DBCommentRepository.java) that implements `CommentRepository` interface and sends comment via [`EmailCommentNotificationProxy`](src/main/java/com/example/bsx/proxy/EmailCommentNotificationProxy.java) which implements `CommentNotificationProxy` interface.
>>>>>>> a948de5 (Using interfaces-1.2)

> ℹ note that, in this version:  
> spring capabilities are used.  
> see [main](src/main/java/com/example/bsx/Main.java) class.  
> also [config](src/main/java/com/example/bsx/config/ProjectConfig.java) class now has multiple entries ('repository', 'service' and 'proxy') as basePackages to scan from.  
> all instantiable classes are @Component annotated.  
> `Comment` which is a model class, is not created as a bean.  
> (because it doesn't have a dependency nor is one)  
> putting `@Component` on interfaces is syntactically correct but meaningless since interfaces can't be initialized and thus can't be created and added to the spring context.
