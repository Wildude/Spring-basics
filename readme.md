# Spring Basics learning
# P2: Implementation  

## U12: Using data sources in Spring apps
**12.1 What is a data source?**  
The **data source** is a component that manages connections to the server handling the DBMS.  
It uses the __JDBC driver__ to get the connections it manages. 
(Every technology vendor provides their own JDBC driver)

> ℹ Without a data source, the app will need to request a new connection for every operation involving the database.  
> (Which causes performance issues)  

> ℹ With a data source, already established connections to the DBMS are reused, and a request to a new connection is made only when necessary.  
> (Improves application performance)

**HikariCP (Hikari connection pool)** is the most commonly used and the default data source of Spring Boot's convention configuration.  

**12.2 Using JdbcTemplate**  
Your app can use a data source to obtain connections to the database server efficiently. But how easily can you write code to work with the data?   
Using JDBC classes provided by the JDK (When learning Java fundamentals), you write verbose blocks of code even for the simplest operations:
```
// Adding a new record to a table
String sql = "INSERT INTO purchase VALUES (?,?)";
try (PreparedStatement stmt = con.prepareStatement(sql)) {
    stmt.setString(1, name);
    stmt.setDouble(2, price);
    stmt.executeUpdate();
} catch (SQLException e) {
    // do something when an exception occurs
}
```
But Spring helps us minimize the code we write for such operations using various alternatives to implement the persistence layer.  
**JdbcTemplate** is the simplest of the tools Spring offers for using a RDB and an excellent choice for small apps (as it doesn't force you to use specific persistence frameworks).  
It's the best choice when the app doesn't have other dependencies and an excellent way to start learning how to implement persistence layer of Spring apps.  
We’ll implement an example, following these steps:  
1. Create a connection to the DBMS.
2. Code the repository logic.
3. Call the repository methods in methods that implement REST endpoints’
actions.

For this app, we have a table “purchase” in a database.   
This table stores details about the products bought from an online shop and the price of the purchase:  

- id—An auto-incrementing unique value that also takes the responsibility of the
primary key of the table
- product—The name of the purchased product
- price—The purchase price

we’ll use:
- **H2** (an in-memory
database)  
excellent for examples and running Integration tests.
- **MySQL** (a free and light technology)

For H2 DB, you don’t have to add the JDBC driver separately because it comes with the dependency you added in the [pom.xml](pom.xml) file.

<a id="H2-dep-starter"></a>

```xml
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <scope>runtime</scope>
</dependency>
```
> The app doesn’t need them for compilation.  
> To instruct Maven we only want these dependencies at runtime, we add the scope tag with the value “runtime.”

We’ll develop a backend service that exposes two endpoints. 
- One endpoint to **add a new record** in the purchase table and
- a second endpoint to **get all the records** from the purchase table.

When working with a database, we implement all the capabilities related to the
persistence layer in classes we (by convention) name **repositories**.

![PurchaseRepository](image-9.png)

We start by adding dependency starter tags for [H2](#h2-dep-starter) and JdbcTemplate: 


```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-jdbc</artifactId>
</dependency>
```

We need to add a table that stores the purchase records. We use [schema.sql](src/main/resources/schema.sql), to write all the structural SQL queries needed to define the database structure. 
(You also find developers name these queries "**data description language**” (**DDL**) ).  
We create purchase table:

```sql
CREATE TABLE IF NOT EXISTS purchase (
id INT AUTO_INCREMENT PRIMARY KEY,
product varchar(50) NOT NULL,
price double NOT NULL
);
```

> ⚠ Using a “schema.sql” file to define the database structure only works for theoretical examples and learning purposes. 
> But in a real-world example, you will need to use a dependency that also allows you to version your database scripts like [Flyway](https://flywaydb.org/) and [Liquibase](https://www.liquibase.org/).

We need a [model](src/main/java/com/example/bsx/model/Purchase.java) class that maps the rows of the purchase table to define the purchase data in our app. 

```java
public class Purchase {
    private int id;
    private String product;
    private BigDecimal price;
    // Omitted getters and setters
}
```
> ℹ When you work with sensitive information such as prices, you should use the **BigDecimal** type instead of double or float to not lose precision when performing simple arithmetic operations.

Spring Boot automaticaly configures a data source and JdbcTemplat instance.  
(when it sees the [H2 dependency](#h2-dep-starter) in [pom.xml](pom.xml))

> ℹ If you use Spring but not Spring Boot, you need to define the DataSource and the JdbcTemplate bean.

We define our `@Repository` [class](src/main/java/com/example/bsx/repository/PurchaseRepository.java):

```
@Repository
public class PurchaseRepository {
    private final JdbcTemplate jdbc;
    public PurchaseRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }
}
```

Finally, you have a JdbcTemplate instance, so you can implement the app’s requirements.  
JdbcTemplate has an `update()` method you can use to execute any query for
data mutation:   
__INSERT__, __UPDATE__ or __DELETE__.   
Pass the __SQL__ and the __parameters__ it needs, and that’s it.  

JdbcTemplate itself: 
- obtains a connection,
- creates a statement,
- treats the SQLException and so on.  

We add a `storePurchase()` method to the `@Repository` class:

```java
public void storePurchase(Purchase purchase) {
    String sql = 
    "INSERT INTO purchase VALUES (NULL, ?, ?)";

    jdbc.update( sql,
        purchase.getProduct(),
        purchase.getPrice() 
    );
}
```

To retrieve data, this time, you’ll write a **SELECT** query.   
Tell JdbcTemplate how to transform the data into `Purchase` objects (your [model class](src/main/java/com/example/bsx/model/Purchase.java)), Using a __RowMapper__:  
an object responsible for transforming a __row__ from the __ResultSet__ into a specific object. 

> __ResultSet__ is the data you get from the DB.  

> Make sure your RowMapper is from `org.springframework.jdbc.core.RowMapper`.

JdbcTemplate calls the RowMapper for each row in the ResultSet, to get back Purchase instance for each row.

```java
public List<Purchase> findAllPurchases() {
    String sql = "SELECT * FROM purchase";
    RowMapper<Purchase> purchaseRowMapper = (r, i) -> {
        Purchase rowObject = new Purchase();
        rowObject.setId(r.getInt("id"));
        rowObject.setProduct(r.getString("product"));
        rowObject.setPrice(r.getBigDecimal("price"));
        return rowObject;
    };
    return jdbc.query(sql, purchaseRowMapper);
}
```
In the lambda expression:
- parameter “r” is the ResultSet, while 
- parameter “i” is an int representing the row number.

Now, it's time to expose these two methods through endpoints defined by a [controller](src/main/java/com/example/bsx/controller/PurchaseController.java) class.

```java
@RestController
@RequestMapping("/purchase")
public class PurchaseController {
    // auto-wire
    private final PurchaseRepository purchaseRepository;
    public PurchaseController(PurchaseRepository purchaseRepository) {
        this.purchaseRepository = purchaseRepository;
    }
    // adding a record in purchase table
    @PostMapping
    public void storePurchase(
        @RequestBody Purchase purchase
    ) {
        purchaseRepository.storePurchase(purchase);
    }
    // viewing all records in purchase table
    @GetMapping
    public List<Purchase> findPurchases() {
        return purchaseRepository.findAllPurchases();
    }
}
```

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


