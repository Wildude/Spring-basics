# Spring Basics learning
# P2: Implementation  

## U9: Using the Spring web scopes 
  
**request scope**: Spring creates an instance of the bean class for every HTTP request.  
the instance exists only for that HTTP request.  
**session scope**: Spring creates an instance and keeps it in the server's memory for the full HTTP session.  
Spring links the instance in the context with the client's session.  
**application scope**: The instance is unique in the application's context, and it's available while it's running.

**9.3 Using application scope**  
All client requests share such bean.  
can't have more instances of the same type.  

> ⚠ not recommended to use (use Databases instead)  

