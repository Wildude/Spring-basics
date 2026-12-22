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

**TESTING THE VALUE A METHOD RETURNS**  
An often encountered case is needed to check the value a method returns.  

> Let's use [LoginController](src/main/java/com/example/bsx/controller/LoginController.java)'s `loginPost()`:

> You follow the same steps:
1. Identify and control the dependencies (assumption):   
We have two `@RequestParam`s: username and password.   
We also have `Model` and [LoginProcessor](src/main/java/com/example/bsx/model/LoginProcessor.java) as dependencies (we need to control).

> We mock `LoginProcessor` so that it returns true on `login()` attempt.

```java
@ExtendWith(MockitoExtension.class)
class LoginControllerUnitTests {

    @Mock
    private Model model;

    @Mock
    private LoginProcessor loginProcessor;

    @InjectMocks
    private LoginController loginController;

    // test method here
    @Test
    public void 
    loginPostLoginSucceedsTest() {
        // test logic
        //
        // assumption step
        //
        // control LoginProcessor mock
        given(loginProcessor.login())
        .willReturn(true);
        //
        // Execution here
    }
}
```
2. Call the tested method (Execution):

```java
// in test logic
// 
// Execution here
// 
String result = 
loginController.loginPost(
    "username", "password", model
);
//
// after execution
```
> Now is where we call `assertEquals()` to make sure the result returned by tested method execution is as expected:
```java
// after execution
assertEquals("login.html", result);
//
// validation here
//
```
3. Verify the tested method behaved as expected (Validation)  

> We check if model's `addAttribute()` method is called with the right parameters:
```java
// validation here
//
verify(model)
.addAttribute("message", 
"You are now Logged in!");
//
// test ends
```
> We can do the same steps for when login fails:

```java
@Test
@DisplayName
(
    "Test what happens " +
    "When login credentials are wrong"
)
public void loginPostLoginFailsTest() {
    // 1. assumption
    //
    // mock loginProcessor.login()
    // to return false
    given(loginProcessor.login())
    .willReturn(false);
    //
    // 2. execution
    //
    String result =
    loginController.loginPost(
        "username", "password", model
    );
    // 
    // verify the return value of
    // the tested method
    assertEquals("login.html", result);
    //
    // 3. validation
    //
    // check if model.addAttribute()
    // is called with the right parameters
    verify(model)
    .addAttribute("message", "Login failed!");
    //
    // test ends
}
```
> Our test method is now ready and can be run by your IDE.

> If using vs-code, make sure you installed:  
> Test Runner for Java extension   
```
vscjava.vscode-java-test
```

> **NOTE**: In a real-world app, a good practice is using `@DisplayName` to describe the test scenario.

see test logic in [LoginControllerUnitTests](src/test/java/com/example/bsx/unit/LoginControllerUnitTests.java) class.
