# Spring Basics learning
# P2: Implementation  

## U13: Using transactions in Spring apps
**13.3 Using transactions**  
We'll write an app that stores account details in a DB table.   
Imagine the backend of an E-wallet app you implement.  
We create the capability to transfer money from one account to the other.

> __Class design__:
- Use a table in a DB to store [Account](src/main/java/com/example/bsx/model/Account.java) details (and money):  
This [table](src/main/resources/schema.sql) has 3 fields:  
    - id (primary key): self incrementing integer value.  
    - name - account's owner.
    - amount - the money they have.
```sql
CREATE TABLE IF NOT EXISTS account (
id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
name varchar(50) NOT NULL,
amount double NOT NULL
);
```
- Implement a `@Repository` [class](src/main/java/com/example/bsx/repository/AccountRepository.java) to work with the data in this table:
- Implement the business logic (money transfer use case) in a `@Service` [class](src/main/java/com/example/bsx/service/TransferService.java).

> We continue using Spring JDBC and H2 DB, so add their dependencies:
```xml
<!-- for JdbcTemplate -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-jdbc</artifactId>
</dependency>

<!-- for H2 (in memory DB) -->
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <scope>runtime</scope>
</dependency>
```
To implement the "transferMoney" use case, we need the following capabilities in the [repository](src/main/java/com/example/bsx/repository/AccountRepository.java) layer:
1. Find account details using account_id.
```java
public Account findAccountById(long id) {
    String sql = 
    "SELECT * FROM account WHERE id = ?";

    return jdbc.queryForObject(sql, 
    new AccountRowMapper(), id);
}
```
2. Update amount for an account.
```java
public void changeAmount(long id, 
BigDecimal amount) {
    String sql = 
    "UPDATE account SET amount = ? WHERE id = ?";

    jdbc.update(sql, amount, id);
}
```
> Remeber, to retrieve data from the database using a SELECT query, you need to provide a __RowMapper__ object.  
> which tells JdbcTemplate how to map each row of the **ResultSet** to your specific [model](src/main/java/com/example/bsx/model/Account.java) object.

> In our case, we need to implement the [RowMapper](src/main/java/com/example/bsx/model/AccountRowMapper.java) object:

```java
public class AccountRowMapper
implements RowMapper<Account> {
    @Override
    public Account mapRow
    (ResultSet resultSet, int i)
    throws SQLException {
        Account a = new Account();
        a.setId(resultSet.getInt("id"));
        a.setName(resultSet.getString("name"));
        a.setAmount(resultSet.getBigDecimal("amount"));
        return a;
    }
}
```
To test the app more easily, let's add the capability to get all account details from the DB (in [AccountRepository](src/main/java/com/example/bsx/repository/AccountRepository.java)):
```java
public List<Account> findAllAccounts() {
    String sql = "SELECT * FROM account";

    return jdbc.query(sql, 
    new AccountRowMapper());
}
```
In the `@Service` class, we implement the logic for the “transfer money” use case.   
[TransferService](src/main/java/com/example/bsx/service/TransferService.java) uses [AccountRepository](src/main/java/com/example/bsx/repository/AccountRepository.java) to manage the data in the account table. The logic the method implements is as follows:  

<a id="step1"></a>
1. Get the source and destination account details to find out the amount in both
accounts.
<a id="step2"></a>
2. Withdraw the transferred amount from the first account by setting a new value,
which is the account minus the amount to be withdrawn.
<a id="step3"></a>
3. Deposit the transferred amount into the destination account by setting a new
value, the current amount of the account plus the transferred amount.

```java
// This method is transactional:
// so it's intercepted by an aspect 
// defined by Spring
@Transactional
public void transferMoney(long idSender,
long idReceiver,
BigDecimal amount) {
    // step1:
    Account sender =
    accountRepository.findAccountById(idSender);
    Account receiver =
    accountRepository.findAccountById(idReceiver);
    // Step2:
    BigDecimal senderNewAmount =
    sender.getAmount().subtract(amount);
    // Step3:
    BigDecimal receiverNewAmount =
    receiver.getAmount().add(amount);
    // Steps 2 and 3:
    accountRepository
    .changeAmount(idSender, senderNewAmount);
    accountRepository
    .changeAmount(idReceiver, receiverNewAmount);
}
```
> Note that: Only steps [2](#step2) and [3](#step3) need to be transactional.

We also add the functionality to retrieve all accounts info:

```java
public List<Account> getAllAccounts() {
    return accountRepository.
    findAllAccounts();
}
```
Now we define the `@Controller` class, [AccountController](src/main/java/com/example/bsx/controller/AccountController.java): 

```java
 // transferring money:
@PostMapping ("/transfer")
public void transferMoney(
    @RequestBody TransferRequest request
) {
    transferService.transferMoney(
        request.getSenderAccountId(),
        request.getReceiverAccountId(),
        request.getAmount()
    );
}
// get all accounts:
@GetMapping ("/accounts")
public List<Account> getAllAccounts() {
    return transferService.getAllAccounts();
}
```
We use an object of type [TransferRequest](src/main/java/com/example/bsx/model/TransferRequest.java), as a parameter in `transferMoney()` controller action to have a clean way to consume the endpoint.   
(without `@RequestHeader`s or `@RequestParam`s for the sender and receiver Ids)  
`TransferRequest` simply models the HTTP request body.

```java
public class TransferRequest {
    private long senderAccountId;
    private long receiverAccountId;
    private BigDecimal amount;
    // getters and setters
}
```
> Such objects that model the data transferred between two apps are known as **Data transfer objects (DTO)s**.

Make sure you have some data in your table before running your app.  
This [sql file](src/main/resources/data.sql) populates the table:  
```sql
INSERT INTO account VALUES 
(DEFAULT, 'Helen Down' , 1000);
INSERT INTO account VALUES 
(DEFAULT, 'Peter Reed' , 1000);

```

![Transactional TransferService](image-12.png)

> ℹ You can also use `@Transactional` on classes to mark all methods as transactions.  
> __Double annotated__ methods override the class's configuration.

> At this point, you may run the app and test the endpoints:  

<a id="get-accounts"></a>
> To get all accounts:
```cmd
curl localhost:8080/accounts
```
<a id="send-money"></a>
> To send money (from account id=1 to id=2):  
```cmd
curl -XPOST localhost:8080/transfer \
-H "content-type:application/json" \
-d \
"{
    \"senderAccountId\": 1,     \"receiverAccountId\": 2, 
    \"amount\": 300
}"
```
However, we haven't written logic to throw runtime exceptions yet, and thus couldn't know if spring intercepts the method and commits (or rollsback) the changes we made.  

> To simulate transaction failure, add this line of code that throws a runtime exception at the end of the `transferMoney()` [service](src/main/java/com/example/bsx/service/TransferService.java) method:
```java
throw new RuntimeException
("Oh no! Something went wrong!");
```
Now calling the endpoints:  
- [get all accounts](#get-accounts): will give you the accounts successfully, but
- [send money](#send-money): will give you an error 500 in the response sent to the client.
You should find the exception in
the app’s console (with stack trace).

