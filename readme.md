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

**15.2.1 Implementing unit tests**  
__Unit tests__ are methods that call a certain __use case__ in __specific conditions__ to __validate behavior__.   

> It's purpose is to validate a single unit of logic’s behavior.

The unit test method defines the conditions in which the use case executes and validates the behavior defined by the app’s requirements.  
They eliminate all the dependencies of the capability they test, covering only a specific, isolated piece of logic.

> Unit tests are valuable because when one fails, you know something is wrong with a particular piece of code.

> They help identify problems in a specific component.

**IMPLEMENTING A FIRST UNIT TEST**  
> In [previous example]() we used a method named `mock()` to create a mock object.  

> But there's a cleaner way to use mocks:

- Use `@ExtendWith(MockitoExtension.class)` to enable mock annotations:
```java
@ExtendWith(MockitoExtension.class)
public class TransferServiceWithAnnotationsUnitTests {
    // fields and methods
}
```
- Use `@Mock` to create a mock object:
```java
@Mock // field
private AccountRepository accountRepository;
```
- Use `@InjectMocks` to create the tested object and inject it into the class's annotated field:
```java
@InjectMocks // field
private TransferService transferService;
```
> With `@InjectMocks`, you create the object to test and instruct the framework to inject __all the mocks (created with `@Mock`)__ in its parameters.  

- now the test method becomes:
```java
@Test
public void moneyTransferHappyFlow() {

    Account sender = new Account();
    sender.setId(1);
    sender.setAmount(new BigDecimal(1000));
    
    Account destination = new Account();
    destination.setId(2);
    destination.setAmount(new BigDecimal(1000));

    given(
        accountRepository
        .findById(sender.getId())
    )
    .willReturn(Optional.of(sender));

    given(
        accountRepository
        .findById(destination.getId())
    )
    .willReturn(Optional.of(destination));

    transferService.transferMoney(1, 2, 
    new BigDecimal(100));

    verify(accountRepository)
    .changeAmount(1, new BigDecimal(900));

    verify(accountRepository)
    .changeAmount(2, new BigDecimal(1100));
    
}
```
> Our test method is now ready and can be run by your IDE.

> If using vs-code, make sure you installed:  
> Test Runner for Java extension   
```
vscjava.vscode-java-test
```

> **NOTE**: In a real-world app, a good practice is using `@DisplayName` to describe the test scenario.

```java
@Test
@DisplayName(
    "Test the amount is transferred " +
    "from one account to another " +
    "if no exception occurs."
)
public void moneyTransferHappyFlow() {
    // test logic
}
```
see test logic in [TransferMoneyUnitTests](src/test/java/com/example/bsx/unit/TransferServiceUnitTests.java) class.
