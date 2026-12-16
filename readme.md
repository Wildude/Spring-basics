# Spring Basics learning
# P2: Implementation  

## U9: Using the Spring web scopes 
  
**request scope**: Spring creates an instance of the bean class for every HTTP request.  
the instance exists only for that HTTP request.  
**session scope**: Spring creates an instance and keeps it in the server's memory for the full HTTP session.  
Spring links the instance in the context with the client's session.  
**application scope**: The instance is unique in the application's context, and it's available while it's running.

**9.2 Using session scope**  
Once a client sends a request to the server, it reserves memory for the request for the whole duration of this session.  
Spring creates an instance of such bean when the HTTP session is created for the client.  
This instance is reused for the same client with an active HTTP session.  
Such approach of storing data is useful to record current user activity on your website.


> ⚠   
> Don't keep too much data on such beans  
> (for performance)  
> for concurrent requests of the same client,  
> race conditions can occur  
> (might imply requests become inter-dependent)  
> (fixed by using databases)

> **Scenario**
Let’s change the application we implemented in [section 9.1]() to:  
-- display a [page](src/main/resources/templates/main.html) (`main.html`) that
only logged-in users can access.   
-- Once a user logs in from this [page](src/main/resources/templates/login.html) (`login.html`), the app redirects them to this page, which displays a welcome message containing the logged-in username and offers the user the option to log out by clicking a link.




> steps:
1. Create a [session-scoped bean](src/main/java/com/example/bsx/service/LoggedUserManagementService.java) to keep the logged-in user’s details.
2. Create the [(main) page](src/main/resources/templates/main.html) a user can only access after login.
3. Make sure a user cannot access the page created at point 1 without [logging in](src/main/resources/templates/login.html) first.
4. Redirect the user from [login (page)](src/main/resources/templates/login.html) to the [main page](src/main/resources/templates/main.html) after successful authentication.

> ℹ The [MainController](src/main/java/com/example/bsx/controller/MainController.java) uses [LoggedUserManagementService](src/main/java/com/example/bsx/service/LoggedUserManagementService.java) (a `@SessionScope`d bean class).  
> also view changes made to:   
> [LoginController](src/main/java/com/example/bsx/controller/LoginController.java), [LoginProcessor](src/main/java/com/example/bsx/model/LoginProcessor.java) and [WebConfig](src/main/java/com/example/bsx/config/WebConfig.java)

> run the app and look up: "localhost:8080"  
> login with the credentials:   
> username = "natalie" and password = "password"  
> you should be redirected to the main webpage


