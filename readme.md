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
Let’s look at the money transfer use case from [U14](): 
> The steps in this piece of logic are as follows:
1. Find the sender’s account details.
```java
Account sender = 
accountRepository.findById(idSender)
.orElseThrow(() -> 
new AccountNotFoundException());
```
2. Find the destination account details.
```java
Account receiver = 
accountRepository.findById(idReceiver)
.orElseThrow(() -> 
new AccountNotFoundException());
```
3. Calculate the new amounts for each account.
```java
BigDecimal senderNewAmount = 
sender.getAmount().subtract(amount);
BigDecimal receiverNewAmount = 
receiver.getAmount().add(amount);
```
4. Update the sender’s account amount.
```java
accountRepository
.changeAmount(idSender, senderNewAmount);
```
5. Update the destination account amount.
```java
accountRepository
.changeAmount(idReceiver, receiverNewAmount);
```

Usually, the most obvious scenarios and the first we write tests for are the __happy flows__: an execution that encountered no exceptions or errors.  

> Any test has three main parts ([figure 15.5](#f15.5)):

1. __Assumptions__—define any __input__ and find any __dependency__ of the logic to be __controlled__ to achieve the __desired flow scenario__.   
> For this point, we’ll answer the following __questions__:   

> what __inputs__ should we provide, and how should __dependencies__ behave for the tested logic to act in the __specific way we want__?

2. __Call/Execution__—call the logic we test to __validate its behavior__.

3. __Validations__—define all the __validations__ to be done for the given __piece of logic__. 
> We’ll answer this __question__: 

> what should happen when this __piece of logic__ is called in the __given conditions__?

<a id="f15.5"></a>
![Unit test steps](image-23.png)

> __NOTE__: These steps are also named:   
> “__arrange__, __act__, and __assert__” or 
> “__given__, __when__, and __then__.” 

In assumption, we first identify the dependencies for the test case.  
> Dependencies are anything the method uses but doesn’t create itself:
- The method’s parameters
- Object instances the method uses but that are not created by it

For our transferMoney() method, these are:
- the 3 parameters (we can provide any values, __easy__)
- `findById()` and `changeAmount()` of [AccountRepository](src/main/java/com/example/bsx/repository/AccountRepository.java).  
(assume they work in a given way, __need control__)

> To control such dependencies, we use __mocks__: a __fake object__ whose __behavior__ we can __control__.

In our case, instead of using the real [AccountRepository](src/main/java/com/example/bsx/repository/AccountRepository.java) object, we use this fake object and control how it behaves to induce all the different executions of the transferMoney() method that we want to test.

After creating a new [test class](), we implement the first test scenario by a creating a new method with `@Test`.

> We use __Junit5 Jupiter__, to implement unit and integration tests.

We create a [TransferService](src/main/java/com/example/bsx/service/TransferService.java)  instance to call the `transferMoney()` method that we want to test. Instead of using a real [AccountRepository](src/main/java/com/example/bsx/repository/AccountRepository.java) instance, we create a mock object that we can control.

> To create a mock object, we use a method named `mock()` provided by a dependency named __Mockito__.

In [TransferMoneyUnitTests](src/test/java/com/example/bsx/unit/TransferServiceUnitTests.java) class:
```java
@Test
public void moneyTransferHappyFlow() {
    AccountRepository accountRepository = 
    mock(AccountRepository.class);
    TransferService transferService = 
    new TransferService(accountRepository);
}
```
> We provide the inputs for the test method:  
> (sender and receiver info):
```java
Account sender = new Account();
sender.setId(1);
sender.setAmount(new BigDecimal(1000));
Account destination = new Account();
destination.setId(2);
destination.setAmount(new BigDecimal(1000));
```

> Using the `given()` method, you tell the mock how to behave when one of its methods is called.   

> In our case, we want the `AccountRepository`’s `findById()` method to return a specific Account instance for a given parameter value.
```java
given(
    accountRepository.findById(sender.getId())
).willReturn(Optional.of(sender));

given(
    accountRepository.findById(destination.getId())
).willReturn(Optional.of(destination));
```
We control the mock’s `findById()` method to return the source account instance when it gets the source account ID and vice-versa.

> We then call the method:  
> we now defined the 3rd parameter:  
> (amount as 100)

```java
transferService.transferMoney(
    sender.getId(),
    destination.getId(),
    new BigDecimal(100)
);
```
Now, what's left is to tell the test what should happen when the tested method executes.  
This method’s purpose is to transfer
the money from one given account to another. So, we expect that it calls the repository instance to change the amounts with the right values.

> To verify a mock’s object’s method has been called, you use the `verify()` method:
```java
verify(accountRepository)
.changeAmount(1, new BigDecimal(900));
verify(accountRepository)
.changeAmount(2, new BigDecimal(1100));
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
