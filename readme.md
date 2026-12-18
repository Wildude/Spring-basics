# Spring Basics learning
# P2: Implementation  

## U10: Implementing REST services
**10.3 Managing the HTTP response**  
**HTTP Response** is how the backend sends data back to the client's requests.  
It holds data as:
- **Response headers**: short pieces of data in the response.
- **Response body**: large data sent in response.
- **Response status**: a short representation of the request's result.

**10.3.2 Setting response status and headers**  
Sometimes parts of data are sent through **headers**, and the **status** is an essential flag in HTTP response to signal the request's result.  
By default, Spring sets common HTTP statuses:
- **200 OK** if no exception was thrown on the server side while processing the
request.
- **404 Not Found** if the requested resource doesn’t exist.
- **400 Bad Request** if a part of the request could not be matched with the way the
server expected the data.
- **500 Error on server** if an exception was thrown on the server side for any reason while processing the request.  
Usually, for this kind of exception, the client can’t do anything, and it’s expected someone should solve the problem on the backend.

However, in some cases, requirements may demand a custom status.  
`ResponseEntity` class (provided by Spring) can be used to customize HTTP response.  
(response body, status and headers)

> see changes made on [CountryController](src/main/java/com/example/bsx/controller/CountryController.java).

> after running project, go on a terminal and run:  
> ```curl -v localhost:8080/france```  
> to see all the info about the HTTP response.  
> (response body, headers and status)