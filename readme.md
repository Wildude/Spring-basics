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

> Why are (written) tests needed instead of manually testing a capability?
- Multiple tests can be run with minimum effort.
- Helps easily understand use-case purpose.  
(Serves as Documentation)
- To gain early feedback about new application issues during the development process.
> Why wouldn't an app's capabilities work a second time if they initially worked?
- Because we continously change the app's source code, to fix bugs or add new features.  
(When you change the source code, you might break previously implemented capabilities)

If you write tests for those capabilities, you can run them any time you change the app to validate things are still working as expected.  
If you affected some existing functionality, you’d find out what happened before delivering your code to production. 

> __Regression testing__ is the approach of constantly testing existing functionality to validate it still works correctly.

A good approach is making sure you test all the relevant scenarios for any specific capability you implement.  
You can then run the tests any time you change something to validate the previously implemented capabilities were not affected by your changes.

Today, we don’t rely only on developers running the tests manually, but we make their execution part of the app’s build process.  
> Generally, development teams use what we call a **continuous integration (CI)** approach:   
- They configure a tool such as __Jenkins__ or __TeamCity__ to run a build process every time a developer makes changes.
- A __continuous integration tool__ is software we use to execute the steps needed to build and sometimes install the apps we implement during the development process.   
- This CI tool also runs the tests and notifies the developers if something has been broken ([figure 15.1](#f15.1)).

<a id="f15.1"></a>
![CI tool](image-22.png)

