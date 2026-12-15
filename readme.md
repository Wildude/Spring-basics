# Spring Basics learning
# P2: Implementation  

## U8: Implementing Web apps with Spring Boot and Spring MVC

**8.1.1 Getting data on the HTTP request**  
In most cases, to send data through HTTP request you use one of the following ways:
- **Request parameter**:  
key-value(s) pair format  
appended to the URI in a request query expression
only for small data  
also known as *query parameters*
- **Request header**:  
similar to request parameters as they are also sent through the HTTP header.   
but don't appear in URI  
still only for small data
- **Path variable**:  
sends data through request path itself  
only for small data  
should be used for mandatory data

**8.1.2 Using request parameters**  
when data to be sent is not large (<= 2000 characters)  
and for optional data  
like searching and filtering use-cases
> ℹ note that, this time:  
> we used a `(defaultValue)` parameter on both `@RequestParam`s (see [HelloController](src/main/java/com/example/bsx/controller/HelloController.java)).  
> now you can look up:   
> "localhost:8080/home"  
> remember that before you have to specify the request parameters on the request query expression.  
> i.e "<URI>?color=<?>&name=<?>" (⚠ "?" is a placeholder).  
> not providing these (only searching "/home") will bring "400 bad request" error as no controller is prepared for that path, if `(defaultValue)` is not used.
