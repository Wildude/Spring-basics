# Spring Basics learning
# P2: Implementation  

## U10: Implementing REST services
**10.3 Managing the HTTP response**  
**HTTP Response** is how the backend sends data back to the client's requests.  
It holds data as:
- **Response headers**: short pieces of data in the response.
- **Response body**: large data sent in response.
- **Response status**: a short representation of the request's result.

**10.3.1 Sending objects as a response body**  
To send objects as a response, the controller's action is made to return that object (known as a **Data transfer object** (**DTO**)).  

> see model class, [Country](src/main/java/com/example/bsx/model/Country.java) and [CountryController](src/main/java/com/example/bsx/controller/CountryController.java).
