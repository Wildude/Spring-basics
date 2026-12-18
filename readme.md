# Spring Basics learning
# P2: Implementation  

## U10: Implementing REST services
**10.3.3 Managing exceptions at the endpoint level**  
> steps:  

1. Catching [exception]()s in the [controller]()'s action and
2. Using `ResponseEntity` class to send a different configuration of the response when the exception occurs.
> Example: let's assume a client making payments with insufficient funds.

> see [PaymentController](src/main/java/com/example/bsx/controller/PaymentController.java):  
> for successful payment completion (No exception), we return a `ResponseEntity` with status "ACCEPTED" and response body type [PaymentDetails](src/main/java/com/example/bsx/model/PaymentDetails.java).  
> And when exception is thrown, status "400 Bad Request" and response body type [ErrorDetials](src/main/java/com/example/bsx/model/ErrorDetails.java).

> after running project, go on a terminal and run:  
> ```curl -X POST -v localhost:8080/payment```  
> to see all the info about the HTTP response.
>> (only gives you the exception flow).  

```
* Request completely sent off
< HTTP/1.1 400
< Content-Type: application/json
< Transfer-Encoding: chunked
< Date: Fri, 18 Dec 2026 20:44:52 GMT
< Connection: close
<
{"message":"Not enough Money to make payment"}* shutting down connection #0
```
