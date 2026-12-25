# Spring Basics learning

## U6: Using aspects with Spring AOP

**aspects** are a way in which spring intercepts method calls and possibly alters their execution.

**6.1 How do aspects work in Spring?**  
an aspect is a piece of logic spring executes when methods are called.  
when defining aspects we define:
- code to be executed, called **aspect**
- when to execute aspect (before, after or instead of method call), called **advice**
- which methods are intercepted, called **pointcut**  

the event triggering aspect execution is called **joinpoint** (which in spring is a method call).  
the bean declaring the intercepted method is called **target object**  
such beans references aren't directly given to from the context, instead a **proxy object** that calls the aspect is given (works same with .getBean() or DI).  
this approach is called **weaving**.  
the proxy object manages each call to the pointcut and applies the aspect.
