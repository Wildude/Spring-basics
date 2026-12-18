# Spring Basics learning
# P2: Implementation  

## U10: Implementing REST services
__REST__ (which stands for __representational state transfer__) is most encountered when implementing communication between two apps.  
It offers access to functionality that the server exposes through __endpoints__ a client can call.  
It's used to establish communication between:   
- a client and a server (through a web app)
- a mobile app and backend
- two backend services

**10.1 Using REST services to exchange data**  
**REST endpoints** are a way to implement communication between 2 apps.  
They are as simple as implementing a controller action mapped to an HTTP method and a path.  
An app calls this controller action through HTTP.  
Because it’s how an app exposes a service through a web protocol, we call this endpoint a **web service**.  
The only difference is that for REST services the Spring MVC dispatcher servlet does not to look for a view (thus no View resolver).   
The server sends back, in the
HTTP response, directly what the controller’s action returns.  

REST endpoint may bring some communication issues:
- if the controller's action takes a long time to complete, the HTTP call to the endpoint might time out and break the communication.
- Sending large data in one call (through HTTP request) might cause the call to timeout and break the communication.
- Too many concurrent calls on an endpoint exposed by a backend component might put too much pressure on the app and cause it to fail.
- The network (which supports the HTTP call) is never 100% reliable, a REST endpoint call might fail because of it. 

