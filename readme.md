# Spring Basics learning
# P2: Implementation  

## U12: Using data sources in Spring apps
**12.3 Customizing the configuration of the data source**  
In the real world, you need more than an in-memory database, and often need to configure the data source as well.  
We’ll change the example we implemented in [section 12.2]() to use a **MySQL** server. You’ll observe the logic in the example doesn’t change, and changing the data source to point to a different database isn’t tricky.  
> Steps:
<a id=""></a>
1. Add a MySQL JDBC driver and configure a data source using the [application.properties](src/main/resources/application.properties) file to point to a MySQL database.   
(We’ll still let Spring Boot define the DataSource bean in the Spring context based on the properties we define)
2. Change the project to define a custom DataSource `@Bean`.  
(and discuss when something like this is needed in real-world scenarios)
