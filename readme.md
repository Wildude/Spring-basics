# Spring Basics learning

## U4: Spring context, using abstractions

**4.1 Using interfaces to define contracts**  
In Java, the interface is an abstract structure you use to declare a specific responsibility.   
An object implementing the interface has to define this responsibility. More objects implementing the same interface can define the responsibility declared by that interface in different ways.  
We can say that the interface specifies the “**what needs to happen**,” while every
object implementing the interface specifies the “**how it should happen**.”  

**4.1.1 Using interfaces for decoupling implementations**  
the following is bad practice:

![bad practice](image.png)

the `DeliveryDetailsPrinter` class should only be concerned with "what needs to happen" (sorting details), not "how".  
`SorterByAddress` sorts by address only, if a different sort means (say by name) is required, the entire class of `DeliveryDetailsPrinter` needs to be re-written.  

i.e:

![rewrite changes](image-1.png)

a better design is one that allows changing the sorting responsibility without affecting the class that uses it.

i.e:

![best practice](image-2.png)  

using interfaces, responsibilities are decoupled.
