# Spring Basics learning
# P2: Implementation

## U7: Understanding Spring boot and Spring MVC
**7.1 What is a web app?**  
it's an app accessed through a web browser.  
It is composed of:  
- **Client side**: what the user directly interacts with (i.e the web browser).  
also known as the **Frontend**.
- **Server side**: recieves requests from clients and sends back data as response.  
also known as the **Backend**.  

**7.1.2 Different ways to implement a web app with spring**  
1. Apps where backend provides the **fully prepared view** in response to the client's request.  
The browser directly interprets the data received from the backend and displays the info to the user.  
2. Apps using **frontend-backend separation**.  
Backend only serves <u>raw data</u>. The browser runs a frontend app that gets the backend responses, processes the data and tells what to display.  

**7.1.3 Using a servlet container**  
a <u>Servlet Container</u> translates HTTP requests and responses to a Java app. It's also referred to as a <u>Web server</u>.  
We use **Tomcat** servlet container.  
a <u>Servlet</u> is a Java object that directly interacts with a servlet container.  
When a servlet container gets an HTTP request, it calls a servlet object's method with the request as a parameter.   
This same method also gets parameters representing HTTP response used by the servlet to send back to the client that made the request.  
The servlet contains the logic of the user's request: ability to prepare a response (including info on how to display the response).
For any path the web client could call, the developer needed to add an instance into the servlet container and configure it. 
 
> Thus, the servlet is an entry point to your app's logic.
