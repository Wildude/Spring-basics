# Spring Basics learning
# P2: Implementation  

## U9: Using the Spring web scopes 
  
**request scope**: Spring creates an instance of the bean class for every HTTP request.  
the instance exists only for that HTTP request.  
**session scope**: Spring creates an instance and keeps it in the server's memory for the full HTTP session.  
Spring links the instance in the context with the client's session.  
**application scope**: The instance is unique in the application's context, and it's available while it's running.

**9.1 Using request scope**  
A request-scoped bean is created for every HTTP request.   
The app can use the instance only for
the request that created it.  
Any new HTTP request (from the same or other clients)
creates and uses a different instance of the same class.  

> **Scenario**
> implement a login functionality using a request-scoped bean to manage the user’s credentials for the login logic.

> ⚠ This is for demonstration purposes only, as authentication and authorization is done by **Spring Security** in real-world projects.

1. a [page](src/main/resources/templates/login.html) containing a login form is created.  
it asks for: _username_ and _password_
2. if we provide the right credentials:  
username = "natalie" & password = "password"  
we see "Logged in", otherwise "Login failed!"

Now we use a Request-scoped bean because:  
1. credentials are sensitive, they shouldn't be stored in memory for longer than the login request.  
2. more users might try loggin in simultaneously, we must ensure concurrency (thread-safe or no race condition).  
> ℹ The [controller](src/main/java/com/example/bsx/controller/LoginController.java) uses [LoginProcessor](src/main/java/com/example/bsx/model/LoginProcessor.java) (a `@RequestScope`d bean class).


> run the app and look up: "localhost:8080"


