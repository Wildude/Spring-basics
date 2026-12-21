# Spring Basics learning
# P2: Implementation  

## U12: Using data sources in Spring apps
**12.3 Customizing the configuration of the data source**  
In the real world, you need more than an in-memory database, and often need to configure the data source as well.  
We’ll change the example we implemented in [section 12.2]() to use a **MySQL** server. You’ll observe the logic in the example doesn’t change, and changing the data source to point to a different database isn’t tricky.  
> Steps:
1. Add a MySQL JDBC driver and configure a data source using the [application.properties](src/main/resources/application.properties) file to point to a MySQL database.   
(We’ll still let Spring Boot define the DataSource bean in the Spring context based on the properties we define)
<a id="step2"></a>
2. Change the project to define a custom DataSource `@Bean`.  
(and discuss when something like this is needed in real-world scenarios)

**[12.3.2 Using a cutom DataSource bean](#step2)**  
Spring Boot knows how to use a DataSource bean if you provide the connection
details in the [application.properties](src/main/resources/application.properties) file. Sometimes this is enough, but in other cases you need to define the bean yourself.

> Such cases are:
- You need to use a specific _DataSource_ implementation based on the conditions you only get at runtime.
- Your app connects to more than one database, so you have to create multiple data sources and distinguish them using qualifiers.
- You have to configure specific parameters of the _DataSource_ object in certain conditions your app has only at runtime.   
For example, depending on the environment where you start the app, you want to have more or fewer connections in the connection pool for performance optimizations.
- Your app uses Spring but not Spring boot.

> in [config](src/main/java/com/example/bsx/config/WebConfig.java) class:  
```java
/*
The connection details are configurable,
so it’s a good idea to continue defining
them outside of the source code. In this
example, we keep them in the
“application.properties” file.
*/
@Value("${custom.datasource.url}")
private String datasourceUrl;
@Value("${custom.datasource.username}")
private String datasourceUsername;
@Value("${custom.datasource.password}")
private String datasourcePassword;
```
> define the _DataSource_ as `@Bean`:  
```java
@Bean
public DataSource dataSource() {
HikariDataSource dataSource =
    new HikariDataSource();
    dataSource.setJdbcUrl(datasourceUrl);
    dataSource.setUsername(datasourceUsername);
    dataSource.setPassword(datasourcePassword);
    dataSource.setConnectionTimeout(1000);
    return dataSource;
}
```
> make changes to [application.properties] file as well:
```properties
custom.datasource.url=jdbc:mysql://localhost/spring_quickly?
useLegacyDatetimeCode=false&serverTimezone=UTC
custom.datasource.username=<user>
custom.datasource.password=<password>
```
We’ll connect our application to **MySQL DBMS**.     
(read [MySQL-flow](#mysqlflow) to start DB server)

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


<a id="mysqlflow"></a>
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

