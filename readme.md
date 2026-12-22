# Spring Basics learning
# P2: Implementation  

## U14: Implementing data persistence with Spring Data
**14.1 What is Spring Data ?**  
**Spring Data** is a Spring ecosystem project, that simplifies persistence layer development by providing implementations according to the persistence technology we use.  
It's a high-level layer, that simplifies persistence implementation by unifying various persistence technologies under the same abstractions.

> Spring Data simplifies the implementation of the persistence layer by doing the
following:
- Providing a common set of abstractions (interfaces) for various persistence technologies.  
- Allowing the user to implement the persistence operations using only the abstractions, for which Spring Data provides the implementations.  

<a id="f14.4"></a>
![With Spring Data](image-16.png)

> [Figure 14.4](#f14.4) shows Spring Data’s position in a Spring app.  

**14.2 How Spring Data works**  
Spring Data project provides different modules for different technologies. These modules are independent on one another, and can be added to your project using different maven dependencies.  
> Thus, there's no such thing as one Spring Data dependency. Instead you have these modules:  
> __Spring Data JDBC__ - connect to the DBMS directly through JDBC (see [Figure 14.5](#f14.5)).   
> __Spring Data Mongo__ - connect to a MongoDB database.  

<a id="f14.5"></a>
![Spring Data JDBC](image-17.png)

The common set of interfaces you extend to define the app's persistence capabilites are:
- **Repository**: Most abstract contract, If you extend it, your app recognizes the interface you write as a particular Spring Data repository.  
You still can't perform predefined operations like adding new records, retrieving all records or getting record by primary key.  
(This interface doesn't declare any method, it's a marker interface)
- __CrudRepository__: Simplest Spring Data contract that also provides some persistence capabilities.   
If you extend it, you get the simplest operations for creating, retrieving, updating, and deleting records.
- __PagingAndSortingRepository__: Extends `CrudRepository` and adds operations related to sorting or retrieving records in chunks of a specific number (pages).

![Spring Data interfaces](image-18.png)

By implementing multiple contracts that extend each other instead of providing you one “fat” contract with all the operations, Spring Data gives your app the possibility to implement only the operations it needs. 

> This approach is a known principle called **interface segregation**.

![Interface segregation](image-19.png)

Spring Data modules might provide specific contracts to the technology they represent.  
For example: 
- Using **Spring Data JPA**, you can also extend  the `JpaRepository` interface directly, which extends `PagingAndSortingRepository` with extra operations applicable only when using specific technologies like **Hibernate** that implement the __Jakarta Persistence API (JPA)__ specification.  
- Using a **MongoDB** (NoSQL technology), Spring Data Mongo module provides `MongoRepository`.
- and so on.

![Specific persistence interfaces](image-20.png)



