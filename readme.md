# Spring Basics learning
# P2: Implementation  

## U8: Implementing Web apps with Spring Boot and Spring MVC

**8.2 Using GET and POST HTTP methods**  
A path and a verb identify an HTTP request.  
Thus far, we only referred to the path and used "GET" method.  
**HTTP method** defines what action the client requests.
- GET - only retrieves data
- POST - adds new data on server
- PUT - changes data on server
- DELETE - deletes data from server

Scenario
---------
For a *product listing web app*, implement 2 use cases:
1. list all products (GET)
2. add product to list (POST)

> we will have a model, service and controller class:  

> service [ProductService](src/main/java/com/example/bsx/service/ProductService.java)  

> we also have a [products.html](src/main/resources/templates/products.html)

> ℹ note that, in this version:  
> GET and POST method get their own annotations.  
> `@GetMapping` and `@PostMapping`.  
> [ProductController](src/main/java/com/example/bsx/controller/ProductController.java) is also modified so that the post method now uses model [Product](src/main/java/com/example/bsx/model/Product.java).