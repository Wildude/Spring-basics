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

**WRITING A TEST FOR EXCEPTION FLOW**  
> In [previous example]() we wrote a test for **happy flow** of the method `transferMoney()`.

We also need to test that the method executes in the desired way when it encounters an exception.

> Such a flow is called an __exception flow__.

In our example, an exception flow could happen if either the sender or the destination account details are not found for the given ID.

So this test method will be similar to happy flow except:  
- We first control the mock so that it returns an empty account when referred to by Id.   
We can use either sender or receiver (assumption):

```java
given(
    accountRepository.
    findById(2L)
)
.willReturn(Optional.empty());
```
- We then use `assertThrows()` 
(execution/validation):
> If you want to check that the method throws an exception, you use `assertThrows()`.  
> You specify the exception, and the tested method.  
> `assertThrows()` method calls the tested method and validates that it throws the expected exception.
```java
assertThrows(
    AccountNotFoundException.class,
    () -> 
    transferService.
    transferMoney(1, 2, new BigDecimal(100))
);
```
- Now we check that no attempt to change either account's amount were made by the mock.  
This means the `changeAmount()` method should not be called. (validation):  

> This is done through the `never()` conditional:

```java
verify(accountRepository, never())
.changeAmount(anyLong(), any());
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
@DisplayName
(
    "Test what happens when " +
    "the receiver account is not found"
)
public void 
moneyTransferDestinationAccountNotFoundFlow() {
    // test logic
}
```
see test logic in [TransferMoneyUnitTests](src/test/java/com/example/bsx/unit/TransferServiceUnitTests.java) class.
