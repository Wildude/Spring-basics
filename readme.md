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
> We will use such beans for learning purposes:  
> example: let's implement login count  
> (that doesn't decrease count for logouts)

> **Scenario**
Let’s change the application we implemented in [section 9.2]() to:  
-- display a login count on the [main page](src/main/resources/templates/main.html).

> steps:
1. Create a [Application-scoped bean](src/main/java/com/example/bsx/service/LoginCountService.java) to count logins.
2. Inject [LoginProcessor](src/main/java/com/example/bsx/model/LoginProcessor.java) with this Application-scoped bean (along with [LoggedUserManagementService](src/main/java/com/example/bsx/service/LoggedUserManagementService.java)).   
Run the method that increases login count from the bean.
3. Inject [MainController](src/main/java/com/example/bsx/controller/MainController.java) the same way.  
Run the method that gets login count from the bean to view it onto the [main page](src/main/resources/templates/main.html).  
4. Modify the body of the [main page](src/main/resources/templates/main.html) to take the attributes from [MainController](src/main/java/com/example/bsx/controller/MainController.java)

> run the app and look up: "localhost:8080"  
> login with the credentials:   
> username = "natalie" and password = "password"  
> you should be redirected to the main webpage  
> which now shows login count as well



