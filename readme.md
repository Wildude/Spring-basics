# Spring Basics learning

## U5: Spring context, Bean scopes and life cycle

**Singleton vs Prototype beans**  
**singleton beans** are beans that are created once and reused everytime they are referred to.
such beans are unique per "bean name" not per type (as we'd think it would be). so for beans say `parrot1` and `parrot2`, despite being the same type each are a singleton in their own sense.  
singleton beans should only be used for immutable data. i.e as the backbone for an app, delegating responsibilies etc...
they are not thread safe and thus are hard to synchronize and will cause race conditions.

**prototype beans** are beans that are created everytime the app requests them from spring. thus, it doesn't matter what bean name is used to refer to the bean type, a new object instance will be created for every request.  
they are used for mutable data, especially if multi-threading is involved. since every thread now uses different object instances race conditions are avoided.

generally, here are the differences:
![bean scopes](image-6.png)

**Eager vs Lazy instanciation**  
*Eager* (default) is when the singleton beans are created as soon tas the context is initialized. this is better for performance since there's no check needed for existing beans, but it can bloat memory for too many beans.  
*Lazy* is when the singleton beans are created only when referred to. bad for performance, and usually reflects on poor app design, however it can be good to save memory (for beans not used all the time).  
use `@Lazy` on top of the singleton beans definition.

> ℹ note that, in this version:  
> the changes in [main](src/main/java/com/example/bsx/Main.java) and
[CommentService](src/main/java/com/example/bsx/service/CommentService.java),  
reflects the appropriate use of prototype scoped bean [`CommentProcessor`](src/main/java/com/example/bsx/model/CommentProcessor.java).
