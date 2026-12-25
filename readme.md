# Spring Basics learning

## U2: Spring context, defining beans

### adding new beans to the spring context programmatically

> steps: 

1. create a [java class](src/main/java/com/example/bsx/model/Parrot.java) whose object will be the bean.  
notice that it's a plain java object (POJO) 

2. create a [config file](src/main/java/com/example/bsx/config/ProjectConfig.java) with `@Configuration` annotation. 
notice it's an empty class.

3. in a [main class](src/main/java/com/example/bsx/Main.java), refer to the [config class](src/main/java/com/example/bsx/config/ProjectConfig.java) when you create the spring context variable.  
however, this time, you use `registerBean()` method of the context variable.  
```
<T> void registerBean(
String beanName,
Class<T> beanClass,
Supplier<T> supplier,
BeanDefinitionCustomizer... customizers);
```

> ℹ in this version you only added a bean of type Parrot:  
> ! note that: this time:  
> since you are programmatically adding beans  
> you use registerBean() to add any bean, any way  
>-- 'beanName' is the name of the bean, `parrot1`.  
>-- 'beanClass' is the type of the bean, `Parrot.Class`.  
>-- 'supplier' is a function interface that returns the bean type, `parrotSupplier` which returns `x`.  
>-- 'customizers' are varargs and they are used to define some property of the bean. ex: primary bean.

