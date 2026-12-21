# Spring Basics learning
# P2: Implementation  

## U12: Using data sources in Spring apps
**12.1 What is a data source?**  
The **data source** is a component that manages connections to the server handling the DBMS.  
It uses the __JDBC driver__ to get the connections it manages. 

In a Java app, the language’s capabilities to connect to a relational database is named **Java Database Connectivity (JDBC)**. It offers a way to connect to a DBMS to work with a DB.   
However, the __JDK__ doesn't provide a specific implementation for a particular technology (like MySQL, Postgres, or Oracle). It only gives the abstractions for objects an app needs to work with a RDB.  
To gain the implemention of this abstraction and connect to a certain DBMS technology, you add a **runtime dependency** named the **JDBC driver**.  
(Every technology vendor provides their own JDBC driver)

<a id="figure-12.3"></a>
![JDBC driver](image-7.png)

The JDBC driver gives you a way to obtain a connection to the DBMS.   
A first option is to use the JDBC driver directly and implement your app to require a connection each time it needs to execute a new operation on the persisted data. You’ll often find this approach when you learn JDBC in a Java fundamentals tutorials. The examples generally use a class named `DriverManager` to get a connection, as presented in the following code snippet:
```
Connection con = DriverManager.getConnection(url, username, password);
```
The `getConnection()` method uses the URL provided as a value for the first parameter to identify the database your app needs to access and the username and password to authenticate the access to the database ([figure 12.4](#figure-12.4)). But requesting a new connection and authenticating each operation again and again for each is a waste of resources and time for both the client and the database server.

> ℹ Without a data source, the app will need to request a new connection for every operation involving the database.  
> (Which causes performance issues)  

<a id="figure-12.4"></a>
![no data source](image-8.png)

A __data source__ is an object whose responsibility is to manage the connections to a database server for the app. It makes sure your app efficiently requests connections from the database, improving the persistence layer operations’ performance.  
It can efficiently manage the connections to minimize the number of unnecessary operations.   
Thus, instead of using the JDBC driver manager directly, we use a data source to retrieve and manage the connections ([figure 12.5](#figure-12.5)).   

> ℹ With a data source, already established connections to the DBMS are reused, and a request to a new connection is made only when necessary.  
> (Improves application performance)

<a id="figure-12.5"></a>
![Data source](image-6.png)

You have multiple choices for data source implementations, but the most commonly used today is the **HikariCP (Hikari connection pool)** data source.  
The convention configuration of Spring Boot also considers HikariCP the default data
source implementation too, and this is what we’ll use in the examples.   
You can find out more about this data source here: https://github.com/brettwooldridge/HikariCP.
HikariCP is open source, and you can help contribute to its development.

