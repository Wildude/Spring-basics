# Spring Basics learning
# P2: Implementation  

## U12: Using data sources in Spring apps
**12.3 Customizing the configuration of the data source**  
In the real world, you need more than an in-memory database, and often need to configure the data source as well.  
We’ll change the example we implemented in [section 12.2]() to use a **MySQL** server. You’ll observe the logic in the example doesn’t change, and changing the data source to point to a different database isn’t tricky.  
> Steps:
<a id="step1"></a>
1. Add a MySQL JDBC driver and configure a data source using the [application.properties](src/main/resources/application.properties) file to point to a MySQL database.   
(We’ll still let Spring Boot define the DataSource bean in the Spring context based on the properties we define)
2. Change the project to define a custom DataSource `@Bean`.  
(and discuss when something like this is needed in real-world scenarios)

**[12.3.1 Defining the data source](#step1)**  
We’ll connect our application, from **H2** to **MySQL DBMS**.  
> Steps:
1. Exclude H2 dependency and add MySQL JDBC driver.
```xml
<!-- for H2 (in memory DB)
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <scope>runtime</scope>
</dependency>
-->

<!-- MySQL JDBC driver 
Oldone has mysql as groupid and
-java instead of -j in the artifact id
(which fails to be recognized by maven)
-->
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>
```
2. Add the connection properties for the new database in [application.properties](src/main/resources/application.properties) file.  
```properties
# two parts of that application.properties snippet are outdated for modern Spring Boot (3.x / 4.x) and MySQL Connector/J (8.x / 9.x):
# 1. spring.datasource.initialization-mode=always was deprecated in Spring Boot 2.5 and removed—it must be spring.sql.init.mode=always.
# 2. useLegacyDatetimeCode=false was removed in MySQL Connector/J 8.0.23+ and will throw a PropertyNotFoundException / SQLNonTransientConnectionException on startup.

spring.datasource.url=jdbc:mysql://localhost:3306/spring_quickly?serverTimezone=UTC
spring.datasource.username=<dbms username>
spring.datasource.password=<dbms password>
spring.sql.init.mode=always
```
> ⚠ Storing secrets (such as passwords) in the properties file is only for examples and tutorials and is not a good practice in production-ready applications.   
> ⚠ Such private details are stored in secret vaults. 

With these couple of changes, the application now uses the MySQL database.  
Spring Boot knows to create the DataSource bean using the `spring.datasource` properties.

**MYSQL flow**  
You can do the following steps either using:   
MySQL workbench or command line.
1. Log in as root (enter your root password)
2. Now you can either [create a new user for future spring connections](mysql-help.md) or just create a database named "spring_quickly" if you choose to use root.  
3. Start the connection:   
On Windows, this is done by checking [services](services.msc) for MySQL80 (or 84) or   
using cmd or powershell:   

check status:
```cmd
sc query MySQL84
```
To start running MySQL (open as admin):
```cmd
net start MySQL84
```
To stop (open as admin):
```cmd
net stop MySQL84
```

4. Edit the [properties](src/main/resources/application.properties) file for the right user credentials (root or new-user)  

> You can now run the app and test the two > endpoints:  
> To add a new record in the purchase table:  
(use exactly this format multiple times)
```
curl -XPOST localhost:8080/purchase \
-H "Content-Type: application/json" \
-d "{
\"product\" : \"Spring Security in Action\",
\"price\" : 25.2
}"
```
> To view all records:
```
curl localhost:8080/purchase
```