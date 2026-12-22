# Spring Basics learning
# P2: Implementation  

## U15: Testing your Spring app
**15.2 Implementing tests in Spring apps**  
You often encounter two testing techniques for Spring apps in real-world projects:
- _Unit tests to validate a method’s logic_.  
The unit tests are short, fast to execute, and focus on only one flow.   
These tests are a way to focus on validating a small piece of logic by eliminating all the dependencies.

- _Spring integration tests to validate a method’s logic and its integration with specific capabilities the framework provides_.  
These tests help you make sure your app’s capabilities still work when you upgrade dependencies.

**15.2.2 Implementing integration tests**  
__Integration tests__ focus on how two or more components __interact__.  

> Writing integration tests helps us mitigate problems that could happen when components work correctly independently but don’t communicate correctly.

> We have a few possibilities:

- Integration between two (or more) __objects of your app__.   
This helps identify problems in how they collaborate if you change one of them.

- Integration of an __object of your app__ with some capability the __framework__ enhances it with.  
This helps identify issues that can occur when you upgrade the framework to a new version.  
The integration test helps you immediately identify if something changed in the framework and the capability the object relies on doesn’t work the same way.

- Integration of the app with its __persistence layer__ (the database).  
Testing how the repository works with the database ensures you quickly identify problems that might occur when upgrading or changing a dependency that helps your app work with persisted data (such as the JDBC driver).

You still follow the same steps of assumptions, execution and validation. Except this time, you don't necessarily mock all dependencies, you allow some to be real to test their communication with the tested method.

> __NOTE__: If you decide __not to mock__ the __repository__ in an integration test, you should use an in-memory database such as __H2 instead of the real database__.  
> This will help you keep your tests independent of the infrastructure that runs the app.   
> Using the real database could cause latencies in test executions and even make tests fail in case of infrastructure or networking problems.   
> Since you test the application and not the infrastructure, you should avoid all this trouble by using a mock in-memory database.

With a Spring app, you’ll generally use integration tests to verify that your app’s behavior correctly interacts with the capabilities Spring provides. 

> We name such a test a “__Spring integration test__.”  
> Unlike a unit test, an integration test enables Spring to create the beans and configure the context (just as it does when running the app).

> steps:

1. Use `@SpringBootTest` to mark the [test class](src/test/java/com/example/bsx/integration/TransferServiceSpringIntegrationTests.java) as a Spring integration test class.

```java
@SpringBootTest
class TransferServiceSpringIntegrationTests {
    // fields and methods
}
```

2. Use `@MockBean` on the mock objects we expect spring to create and add to the context.  
> __NOTE__: `@MockBean` is a Spring Boot annotation. If you have a plain Spring app you won’t be able to use `@MockBean`. However, you can still use the same approach by using `@ExtendWith(SpringExtension.class)` on the [test](src/test/java/com/example/bsx/integration/TransferServiceSpringIntegrationTests.java) class (beyond the scope of discussion).

```java
@MockBean // field
private AccountRepository accountRepository;
```

3. Use `@Autowired` to inject the `@MockBean`s into the tested object.

```java
@Autowired // field
private TransferService transferService;
```

4. Use the steps for testing to define the test method

```java
@Test
@DisplayName
(
    "Test integration between " +
    "TransferService and Spring"
)
void transferServiceTransferAmountTest() {
    // 1. assumption
    //
    // sender input
    Account sender = new Account();
    sender.setId(1);
    sender.setAmount(new BigDecimal(1000));
    // receiver input
    Account receiver = new Account();
    receiver.setId(2);
    receiver.setAmount(new BigDecimal(1000));
    // mock findById() to return sender
    when(accountRepository.findById(1L))
    .thenReturn(Optional.of(sender));
    // mock findById() to return receiver
    when(accountRepository.findById(2L))
    .thenReturn(Optional.of(receiver));
    // 
    // 2. execution
    //
    transferService
    .transferMoney(1, 2, new BigDecimal(100));
    //
    // 3. validation
    //
    // check changeAmount() for sender id
    verify(accountRepository)
    .changeAmount(1, new BigDecimal(900));
    // check changeAmount() for receiver id
    verify(accountRepository)
    .changeAmount(2, new BigDecimal(1100));
    //
    // test ends
}
```

> Our test method is now ready and can be run by your IDE.

> __Note__:   
> replace `@MockBean` (old) with `@MockitoBean`.  
> The test class is a Spring integration test class, so it requires to run spring.   
> If it can't find a [main](src/main/java/com/example/bsx/MainWeb.java) method with proper [config](src/main/java/com/example/bsx/config/WebConfig.java) file (to create the tested object or mocks as beans), it will fail.   
> So annotate the test class with:   
> `@SpringBootTest (classes = MainWeb.class)`

> If using vs-code, make sure you installed:  
> Test Runner for Java extension   
```
vscjava.vscode-java-test
```

> **NOTE**: In a real-world app, a good practice is using `@DisplayName` to describe the test scenario.

see test logic in [TransferServiceSpringIntegrationTests](src/test/java/com/example/bsx/integration/TransferServiceSpringIntegrationTests.java) class.

