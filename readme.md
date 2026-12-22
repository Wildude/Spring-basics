# Spring Basics learning
# P2: Implementation  

## U13: Using transactions in Spring apps
**13.1 Transactions**  
A **transaction** is a defined set of __mutable__ operations that either execute altogether or not at all.  

> This is referred to as **atomicity**.  

Transactions are essential in apps because they ensure the data consistency if any step of the use case fails when the app already changed data. 
> __commit__: the successful end of a transaction when the app stores all the changes made by the transaction's mutable operations.

> __rollback__: the transaction ends with rollback when the app restores the data to the way it looked at the beginning of the transaction to avoid data inconsistencies.

> __Scenario__: a (simplified) transfer money functionality consisting of two steps:

1. Withdraw money from the source account.
2. Deposit money into the destination account.

**13.2 How transactions work in spring**  
Spring transactions are intercepted as **aspects**.  
We use `@Transactional` to mark a method as a transaction.  
Spring autoconfigures the aspect and applies the transaction logic for the operations executed by that method.

![Spring transactional aspect](image-10.png)

By default, if the intercepted method throws any runtime exception, the aspect rolls back the transaction.   
⚠ It’s not enough that some operation inside the `transferMoney()` method throws a runtime exception, the transactional method should throw the exception further so that the aspect knows it should rollback the changes.  
If the method treats the exception in its logic and doesn’t throw the exception further, the aspect can’t know the exception occurred.  

![Self-treated exception](image-11.png)

If the intercepted method didn’t throw a runtime exception, the transaction is committed.