# Spring Basics learning
# P2: Implementation  

## U10: Implementing REST services
**10.3.3 Managing exceptions at the endpoint level**  

This previous approach is good, however, in a more complex application, exception management is separated.  
- The same exception has to be managed for (some) multiple endpoints  
(we don’t want to introduce duplicated code).   
- Exception logic is put in one place to understand a specific case.  

Use a **REST controller advice**:  
an **aspect** (`@RestControllerAdvice`) that intercepts exceptions thrown by controllers’ actions.


> see [PaymentController](src/main/java/com/example/bsx/controller/PaymentController.java)'s action   
> (which should send a `ResponseEntity` of status "ACCEPTED" and body [PaymentDetails](src/main/java/com/example/bsx/model/PaymentDetails.java))  
> intercepted by:  
> [ExceptionControllerAdvice](src/main/java/com/example/bsx/aspect/ExceptionControllerAdvice.java)'s `@ExceptionHandler` method  
> which returns a `ResponseEntity` of status "400 Bad Request" and body [ErrorDetials](src/main/java/com/example/bsx/model/ErrorDetails.java). 

> after running project, go on a terminal and run:  
> ```curl -X POST -v localhost:8080/payment```  
> to see all the info about the HTTP response.
>> (only gives you the exception flow).  

```
* Request completely sent off
< HTTP/1.1 400
< Content-Type: application/json
< Transfer-Encoding: chunked
< Date: Fri, 18 Dec 2026 21:19:23 GMT
< Connection: close
<
{"message":"Not enough money to make payment"}* shutting down connection #0
```
