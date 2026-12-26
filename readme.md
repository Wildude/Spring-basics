# Spring Basics learning
# P2: Implementation  

## U10: Implementing REST services
**10.2 Implementing a rest endpoint**  
Spring uses **Spring MVC** mechanisms behind REST endpoints.  
`@ResponseBody` tells the dispatcher servlet that the controller's action doesn't return a view name but the data sent directly in the HTTP response.  
> see [HelloController](src/main/java/com/example/bsx/controller/HelloController.java), which now uses two REST endpoints.
