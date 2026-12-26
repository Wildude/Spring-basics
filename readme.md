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

**8.1.3 Using path variables**   
instead of using request parameters, you can directly set variable values in the path:  
i.e 'URI'/home/blue  
might make website easier to find for a search engine  
but gets harder to read for more than one value provided as path variable  
used best for mandatory values  

> use '{param}' i.e `@RequestMapping("/path/{param})` and `@PathVariable` on the parameter.  
> 'param' is any parameter name like 'color' or 'name'  
> (see [HelloController](src/main/java/com/example/bsx/controller/HelloController.java))
> now you can look up:   
> "localhost:8080/home/blue"  (or any color value)

