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
