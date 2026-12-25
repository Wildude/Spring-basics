# Spring Basics learning

## U4: Spring context, using abstractions

**4.1.3 Implementing the requirement without using a framework**   
In standard real-world applications:  
- objects that implement use cases are called "**services**".
- objects that work directly with a database are called "**repositories**".  
(or sometimes "**data access objects (DAO)**")
- objects that establish communication with something outside the app are called "**proxies**".

For our case, we use a `CommentService` to `publishComment()` by __storing the comment__ in a repository and __notifying a proxy__ about it.  
here's how not to do it:

![bad practice](image-3.png)

responsibilities of `CommentRepository` and `CommentNotificationProxy` need to be decoupled off of `CommentService` class.  
> what if we don't store in a database in the future?

> what if we don't send via only email in the future?

here's a better way to do it:

![best practice](image-4.png)

now `CommentService` can store comment via `DBCommentRepository` that implements `CommentRepository` interface and sends comment via `EmailCommentNotificationProxy` class, which implements `CommentNotificationProxy` interface.

> ℹ note that, in this version:  
> spring capabilities are not used.  
> see [main](src/main/java/com/example/bsx/Main.java) class.
