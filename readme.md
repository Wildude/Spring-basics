# Spring Basics learning
# P2: Implementation  

## U14: Implementing data persistence with Spring Data
**14.1 What is Spring Data ?**  
**Spring Data** is a Spring ecosystem project, that simplifies persistence layer development by providing implementations according to the persistence technology we use.  
It's a high-level layer, that simplifies persistence implementation by unifying various persistence technologies under the same abstractions.

![Spring Data](image-13.png)

So far, we used JDBC, which directly connects to a relational DBMS through a driver manager. But JDBC isn’t the only approach you can use to connect to a relational database.   
Another common way to implement data persistence is using an **ORM framework**, such as **Hibernate**.   
And relational databases aren’t the only kind of persisting data technologies. An
app might use one of the various **NoSQL technologies** out there to persist data.

<a id="f14.2"></a>
![No Spring Data](image-14.png)

> [Figure 14.2](#f14.2) shows you some of Spring’s alternatives to persist data.   
> Each alternative has its own way of implementing the app’s repositories. Sometimes, you even have more options to implement the app’s persistence layer for one technology (such as JDBC, where you can use JdbcTemplate or work directly with JDK). 

Having so many ways to implement the app’s persistence capabilities adds complexity.  
The diagram gets more complicated if we include ORM frameworks such as Hibernate.  
Your app could use JDBC
directly in various ways, but it could also rely on a framework implemented over JDBC.

<a id="f14.3"></a>
![Hibernate and JDBC](image-15.png)

> [Figure 14.3](#f14.3) shows Hibernate’s place in the scene.   

> Spring Data simplifies the implementation of the persistence layer by doing the
following:
- Providing a common set of abstractions (interfaces) for various persistence technologies.  
This way, you use a similar approach for implementing the persistence for different technologies.
- Allowing the user to implement the persistence operations using only the abstractions, for which Spring Data provides the implementations.  
This way, you write less code, so you more quickly implement the app’s capabilities. With less written code, the app also becomes easier to understand and maintain.


<a id="f14.4"></a>
![With Spring Data](image-16.png)

> [Figure 14.4](#f14.4) shows Spring Data’s position in a Spring app.  
> As you observe, Spring Data is a high-level layer over the various ways to implement the persistence.   
> So, whichever is your choice to implement your app’s persistence, if you use Spring Data, you’ll write the persistence operations similarly.