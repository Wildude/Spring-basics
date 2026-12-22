# Spring Basics learning
# P2: Implementation  

## U14: Implementing data persistence with Spring Data

**14.2 How Spring Data works**  
Spring Data project provides different modules for different technologies. 
> Thus, you have the module:  
> __Spring Data JDBC__ - connect to the DBMS directly through JDBC (see [Figure 14.5](#f14.5)).   

<a id="f14.5"></a>
![Spring Data JDBC](image-17.png)

The common set of interfaces you extend to define the app's persistence capabilites are:
- **Repository**: Most abstract contract, doesn't declare any method, it's a marker interface.
- __CrudRepository__: Simplest Spring Data contract, provides *CRUD* capabilities.   

- __PagingAndSortingRepository__: Extends `CrudRepository`, for sorting or paginating records.

![Spring Data interfaces](image-18.png)

> This approach is a known principle called **interface segregation**.

![Interface segregation](image-19.png)

Spring Data modules might provide specific contracts to the technology they represent.  
For example: 
- Using **Spring Data JPA**, you can also extend  the `JpaRepository` interface directly, which extends `PagingAndSortingRepository` with extra operations applicable only when using specific technologies like **Hibernate** that implement the __Jakarta Persistence API (JPA)__ specification.  

**14.3 Using Spring Data JDBC**  
To use Spring Data JDBC to implement the persistence layer of a Spring app, all you need to do is extend a Spring Data contract.  
In addition to implementing a plain repository, you’ll also create and use custom repository operations.

> **Scenario**: consider a scenario similar to the one in [U13]().

> E-wallet app, with "transferMoney" use case.

> We’ll use an H2 in-memory DB.

We also need to add dependencies in [pom.xml](pom.xml):

```xml
<!-- Spring Data JDBC module -->
<dependency>
<groupId>org.springframework.boot</groupId>
<artifactId>spring-boot-starter-data-jdbc</artifactId>
</dependency>
<dependency>
<!-- H2 (in memory) database -->
<groupId>com.h2database</groupId>
<artifactId>h2</artifactId>
<scope>runtime</scope>
</dependency>
```
We use (create) a [schema](src/main/resources/schema.sql) and [add two records](src/main/resources/data.sql) of the Account table. We also create [Account](src/main/java/com/example/bsx/model/Account.java) class except this time, we use `@Id` to indicate primary key field to Spring Data.

```java
// in Account class
@Id
private long id;
//
```
Now, we implement the Spring Data repository.  
We only need CRUD operations for this app, so our interface extends `CrudRepository`.  
All Spring Data interfaces have two generic types you need to provide:
- The **model class** (sometimes called **entity**), for which you write the repository.
- The **primary key field type**

Thus, [AccountRepository](src/main/java/com/example/bsx/repository/AccountRepository.java) (which is now an interface) will look like:
```java
public interface AccountRepository
extends CrudRepository<Account, Long> {

}
```
Spring Data now provides you with simple CRUD operations, but can’t give you all the possible operations you could implement with SQL queries.

Spring Data knows to interpret the method’s names based on some naming definition rules and creates the SQL query behind the scenes for you. For example, say you want to write an operation to get all the accounts for a given name. In Spring Data, you can write a method with the following name: __findAccountsByName__.
- When the method name starts with “__find__”, Spring Data knows you want to __SELECT__
something.
- Next, the word "__Accounts__" tells Spring Data what you want to SELECT.
- After the “__By__” in the method’s name, Spring Data expects to get the query’s
condition (the __WHERE__ clause)
- In our case, we want to select “__ByName__,” so Spring Data translates this to __WHERE name = ?__.

![Spring Data method name](image-21.png)

> You can even name the method __findByName__.  
> Since the method is in the [AccountRepository](src/main/java/com/example/bsx/repository/AccountRepository.java) interface, Spring Data will know we are referring to Accounts.

```java
// in AccountRepository interface
List<Account> 
findAccountsByName(String name);
//
```
This functionality does have disadvantages:  
- For complex queries, method name will be large and difficult to read.
- Method name can be refactored (by mistake), and affect the app's behavior.
- Need to learn Spring Data's naming rules.
- Since Spring Data has to translate the method name into a query, performance is affected on boot.

Simplest way to avoid these problems is using `@Query`, to specify the SQL query run when the method is called. Spring Data will use the query you provide so naming doesn't matter now.

```java
// in AccountRepository interface
@Query
("SELECT * FROM account WHERE name = :name")
List<Account> 
findAccountsByName(String name);
//
```

You use `@Query` to define any query, but if your query changes data, you also need to use  `@Modifying`.
> ⚠ If you use __UPDATE__, __INSERT__, or __DELETE__, you need to use `@Modifying`.

```java
// in AccountRepository interface
@Modifying
@Query
("UPDATE account SET amount = :amount WHERE id = :id")
void 
changeAmount(long id, BigDecimal amount);
//
```
> Don’t worry that you only wrote the interface.   
> Spring Data creates a dynamic implementation and adds a bean to your app’s context.

You inject [AccountRepository](src/main/java/com/example/bsx/repository/AccountRepository.java) into [TransferService](src/main/java/com/example/bsx/service/TransferService.java) as always, except this time, there are a few changes:  

Retrieving all accounts:
```java
public Iterable<Account> getAllAccounts() {
    return accountRepository.findAll();
}
```
> Note that, `findAll()` is inherited from `CrudRepository`.

Find accounts by name:
```java
public List<Account> 
findAccountsByName(String name) {
    return accountRepository
    .findAccountsByName(name);
}
```
You also make these changes in `transferMoney()`:
```java

Account sender =
accountRepository.findById(idSender)
.orElseThrow(() -> new AccountNotFoundException());

Account receiver =
accountRepository.findById(idReceiver)
.orElseThrow(() -> new AccountNotFoundException());

```
> Also note that `findById()` is provided by Spring Data without the need to even declare it. 

You will need to define a `RuntimeException` called [AccountNotFoundException](src/main/java/com/example/bsx/Exception/AccountNotFoundException.java) (empty class).

[AccountController](src/main/java/com/example/bsx/controller/AccountController.java) is injected with [TransferService](src/main/java/com/example/bsx/service/TransferService.java) with some changes:  

Retrieving all accounts:
```java
@GetMapping("/accounts")
public Iterable<Account> 
getAllAccounts(
@RequestParam(required = false) 
String name) 
{
    if (name == null) 
        return 
        transferService.getAllAccounts(); 
    else 
        return transferService.
        findAccountsByName(name);
}
```
> Run the project, then open a terminal and run:  

> to "transferMoney":
```cmd
curl -XPOST localhost:8080/transfer -H "content-type:application/json" -d "{\"senderAccountId\": 1,\"receiverAccountId\": 2, \"amount\": 300}"
```
> to retrieve info by name:
```cmd
curl localhost:8080/accounts?name=Helen+Down
```
> to retrieve all accounts:
```cmd
curl localhost:8080/accounts
```



