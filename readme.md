# Spring Basics learning
# P2: Implementation  

## U15: Testing your Spring app
A __test__ is a a single __piece of logic__ whose purpose is to __validate__ that a __specific capability__ of your app __works as expected__.  

tests are catagorized into two:
- **Unit tests** - focus on an isolated piece of logic.
- **Integration tests** - focus on validating that multiple components interact with one another.

Tests are essential for any application. They ensure that the changes we make
during the app’s development process don’t break existing capabilities (or at least
they make errors less likely) and also serve as documentation.

**15.1 Writing correctly implemented tests**  
We write tests to __validate__ the logic implemented by a __specific method__ in the project __works in the desired way__.  
When you test a method, you need to __validate multiple scenarios__ (behaviour based on different inputs).  
For each scenario, you write a __test method__, in a [test class]() (in [test](src/test/) folder).
A __test class__ should focus only on a particular method whose logic you test.

> Let’s take the money transfer use case from  [U13]() and [U14]().   

> The use case had only four steps:
1. Find the source account details in the database.
2. Find the destination account details in the database.
3. Calculate the new amounts for the two accounts after the transfer.
4. Update the accounts’ amount values in the database.

> Even with only these steps, we can still find multiple scenarios relevant for testing:

> Test what happens if:

<a id="test1"></a>
1. The app can’t find the source account details.
<a id="test2"></a>
2. The app can’t find the destination account details.
<a id="test3"></a>
3. The source account doesn’t have enough money.
<a id="test4"></a>
4. The amounts update fails.
<a id="test5"></a>
5. All the steps work fine.

For each test scenario, you need to understand how the app should behave and write
a test method to validate it works as desired. 

For example, if for [test case 3](#test3), you don’t want to allow a transfer to happen if the source account doesn’t have enough money, you’ll test that the app throws a specific exception and the transfer doesn’t happen.  
But depending on the app’s requirements, you could allow a defined credit limit for the source account. In such a case, your test needs to take this limit into consideration as well.

A critical thing to observe is that we can find multiple relevant test scenarios, even
for a small method—another reason to keep the methods in your application small!   
If you write large methods with many lines of code and parameters that focus on multiple things simultaneously, identifying the relevant test scenario becomes extremely difficult. 

> We say that the app’s testability decreases when you fail to separate the different responsibilities into small and easy-to-read methods.


