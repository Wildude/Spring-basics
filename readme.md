# Spring Basics learning
# P2: Implementation  

## U13: Using transactions in Spring apps
**13.1 Transactions**  
A **transaction** is a defined set of __mutable__ operations that either execute altogether or not at all.  

> This is referred to as **atomicity**.  

Transactions are essential in apps because they ensure the data consistency if any step of the use case fails when the app already changed data. 

> __Scenario__: a (simplified) transfer money functionality consisting of two steps:

1. Withdraw money from the source account.
2. Deposit money into the destination account.

A transaction **commits** when it ends with all steps successfully executed. That means the app persists the data changes.  
If step1 executes but step2 fails, the app reverts the changes step1 made. This operation is named a **rollback**.
