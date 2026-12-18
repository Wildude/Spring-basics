# Spring Basics learning
# P2: Implementation  

## U10: Implementing REST services
**10.4 Using request body to get data from client**  
In addition to __request parameters__ and __path variables__ (discussed in [P2-U8]()), __request bodies__ can be used to send larger data (50 - 100 characters) from client to server.  
Use `@RequestBody` on the parameters of the controller's action.  
By default, Spring assumes JSON and will try to decode the string into an instance of the parameter.  
In the case Spring cannot decode the JSON-formatted string
into that type, the app sends back a response with the status “400 Bad Request.”  
For demo, we use previous example to:  
1. Send [PaymentDetails](src/main/java/com/example/bsx/model/PaymentDetails.java) as `@ResponseBody` into [PaymentController](src/main/java/com/example/bsx/controller/PaymentController.java)'s `makePayment()` post action.
2. Amount is printed both on server's console (Logged by `PaymentController`) and sent back as response body, back to the client.


> see [PaymentController](src/main/java/com/example/bsx/controller/PaymentController.java)'s action   
> (which should send a `ResponseEntity` of status "ACCEPTED" and body [PaymentDetails](src/main/java/com/example/bsx/model/PaymentDetails.java))  

> after running project, go on a terminal and run:  
> ```curl -XPOST -v localhost:8080/payment -d "{\"amount\":1000}" -H "Content-Type: application/json"```  
> see that both the console and curl give you info.  
curl info:
```
* upload completely sent off: 15 bytes
< HTTP/1.1 202
< Content-Type: application/json
< Transfer-Encoding: chunked
< Date: Fri, 18 Dec 2026 21:52:56 GMT
<
{"amount":1000.0}* Connection #0 to host localhost left intact
```
