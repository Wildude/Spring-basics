# Spring Basics Learning
**Book used**: Spring Start Here - Learn what you need and learn it well -- Laurentiu Spilca   
©2021 by Manning Publications Co. All rights reserved.

![Spring-start-here](Spring-start-here.png)


## Spring start here

<details open>
<summary><strong>Part 1: Fundamentals</strong></summary>

> <details>
> <summary><strong>Chapter 1: Spring in the real world</strong></summary>
>
> > * [1.1 Why should we use frameworks?]() 
> > * [1.2 The Spring ecosystem]()
> > * [1.3 Spring in real-world scenarios]()
> > * [1.4 When not to use frameworks]()
> > * [1.5 What will you learn in this book]()
> </details>

> <details>
> <summary><strong>Chapter 2: The Spring context: Defining beans</strong></summary>
>
> > * [2.1 Creating a Maven project]() 
> > * [2.2 Adding new beans to the Spring context]()
> >     * [2.2.1 Using the @Bean annotation to add beans into the Spring context](https://github.com/Wildude/Spring-basics/tree/P1-U2.1)
> >     * [2.2.2 Using stereotype annotations to add beans to the Spring context](https://github.com/Wildude/Spring-basics/tree/P1-U2.2.2)
> >     * [2.2.3 Programmatically adding beans to the Spring context](https://github.com/Wildude/Spring-basics/tree/P1-U2.2.3)
> </details>

> <details>
> <summary><strong>Chapter 3: The Spring context: Wiring beans</strong></summary>
>
> > * [3.1 Implementing relationships among beans defined in the configuration file](https://github.com/Wildude/Spring-basics/tree/P1-U3.1) 
> >     * [3.1.1 Wiring the beans using a direct method call between the @Bean methods](https://github.com/Wildude/Spring-basics/tree/P1-U3.1.1)
> >     * [3.1.2 Wiring the beans using the @Bean annotated method's parameter](https://github.com/Wildude/Spring-basics/tree/P1-U3.1.2)
> > * [3.2 Using the @Autowired annotation to inject beans](https://github.com/Wildude/Spring-basics/tree/)
> >     * [3.2.1 Using @Autowired to inject the values through the class fields](https://github.com/Wildude/Spring-basics/tree/P1-U3.2.1)
> >     * [3.2.2 Using @Autowired to inject the values through the constructor](https://github.com/Wildude/Spring-basics/tree/P1-U3.2.2)
> >     * [3.2.3 Using dependency injection through the setter](https://github.com/Wildude/Spring-basics/tree/P1-U3.2.3)
> > * [3.3 Dealing with circular dependencies]()
> > * [3.4 Choosing from multiple beans in the Spring context](https://github.com/Wildude/Spring-basics/tree/P1-U3.4)
> </details>

> <details>
> <summary><strong>Chapter 4: The Spring context: Using abstractions</strong></summary>
>
> > * [4.1 Using interfaces to define contracts](https://github.com/Wildude/Spring-basics/tree/P1-U4) 
> >     * [4.1.1 Using interfaces for decoupling implementations](https://github.com/Wildude/Spring-basics/tree/P1-U4)
> >     * [4.1.2 The requirement of the scenario](https://github.com/Wildude/Spring-basics/tree/P1-U4)
> >     * [4.1.3 Implementing the requirement without using a framework](https://github.com/Wildude/Spring-basics/tree/P1-U4.1.3)
> > * [4.2 Using dependency injection with abstractions](https://github.com/Wildude/Spring-basics/tree/P1-U4.2)
> >     * [4.2.1 Deciding which objects should be part of the Spring context]()
> >     * [4.2.2 Choosing what to auto-wire from multiple implementations of an abstraction](https://github.com/Wildude/Spring-basics/tree/P1-U4.2.2)
> > * [4.3 Focusing on object responsibilities with stereotype annotations](https://github.com/Wildude/Spring-basics/tree/P1-U4.3)
> </details>

> <details>
> <summary><strong>Chapter 5: The Spring context: Bean scopes and life cycle</strong></summary>
>
> > * [5.1 Using the singleton bean scope](https://github.com/Wildude/Spring-basics/tree/P1-U5) 
> >     * [5.1.1 How singleton beans work](https://github.com/Wildude/Spring-basics/tree/P1-U5)
> >     * [5.1.2 Singleton beans in real-world scenarios](https://github.com/Wildude/Spring-basics/tree/P1-U5)
> >     * [5.1.3 Using eager and lazy instantiation](https://github.com/Wildude/Spring-basics/tree/P1-U5)
> > * [5.2 Using the prototype bean scope](https://github.com/Wildude/Spring-basics/tree/P1-U5)
> >     * [5.2.1 How prototype beans work](https://github.com/Wildude/Spring-basics/tree/P1-U5)
> >     * [5.2.2 Prototype beans in real-world scenarios](https://github.com/Wildude/Spring-basics/tree/P1-U5)
> </details>

> <details>
> <summary><strong>Chapter 6: Using aspects with Spring AOP </strong></summary>
>
> > * [6.1 How aspects work in Spring](https://github.com/Wildude/Spring-basics/tree/P1-U6) 
> > * [6.2 Implementing aspects with Spring AOP](https://github.com/Wildude/Spring-basics/tree/P1-U6.2.1)
> >     * [6.2.1 Implementing a simple aspect](https://github.com/Wildude/Spring-basics/tree/P1-U6.2.1_1)
> >     * [6.2.2 Altering the intercepted method's parameters and the returned value](https://github.com/Wildude/Spring-basics/tree/P1-U6.2.2_1)
> >     * [6.2.3 Intercepting annotated methods](https://github.com/Wildude/Spring-basics/tree/P1-U6.2.3)
> >     * [6.2.4 Other advice annotations you can use](https://github.com/Wildude/Spring-basics/tree/P1-U6.2.4)
> > * [6.3 The aspect execution chain](https://github.com/Wildude/Spring-basics/tree/P1-U6.3_1)
> </details>

</details>



<details open>
<summary><strong>Part 2: Implementation</strong></summary>

> <details>
> <summary><strong>Chapter 7: Understanding Spring Boot and Spring MVC</strong></summary>
>
> > * [7.1 What is a web app?](https://github.com/Wildude/Spring-basics/tree/P2-U7) 
> >     * [7.1.1 A general overview of a web app](https://github.com/Wildude/Spring-basics/tree/P2-U7)
> >     * [7.1.2 Different fashions of implementing a web app with Spring](https://github.com/Wildude/Spring-basics/tree/P2-U7)
> >     * [7.1.3 Using a servlet container in web app development](https://github.com/Wildude/Spring-basics/tree/P2-U7)
> > * [7.2 The magic of Spring Boot]()
> >     * [7.2.1 Using a project initialization service to create a Spring Boot project]()
> >     * [7.2.2 Using dependency starters to simplify the dependency management]()
> >     * [7.2.3 Using autoconfiguration by convention based on dependencies]()
> > * [7.3 Implementing a web app with Spring MVC](https://github.com/Wildude/Spring-basics/tree/P2-U7.3)
> </details>

> <details>
> <summary><strong>Chapter 8: Implementing web apps with Spring Boot and Spring MVC</strong></summary>
>
> > * [8.1 Implementing web apps with a dynamic view](https://github.com/Wildude/Spring-basics/tree/P2-U8.1) 
> >     * [8.1.1 Getting data on the HTTP request](https://github.com/Wildude/Spring-basics/tree/P2-U8.1.1)
> >     * [8.1.2 Using request parameters to send data from client to server](https://github.com/Wildude/Spring-basics/tree/P2-U8.1.2)
> >     * [8.1.3 Using path variables to send data from client to server](https://github.com/Wildude/Spring-basics/tree/P2-U8.1.3)
> > * [8.2 Using the GET and POST HTTP methods](https://github.com/Wildude/Spring-basics/tree/P2-U8.2_1)
> </details>

> <details>
> <summary><strong>Chapter 9: Using the Spring web scopes</strong></summary>
>
> > * [9.1 Using the request scope in a Spring web app](https://github.com/Wildude/Spring-basics/tree/P2-U9.1_1) 
> > * [9.2 Using the session scope in a Spring web app](https://github.com/Wildude/Spring-basics/tree/P2-U9.2)
> > * [9.3 Using the application scope in a Spring web app](https://github.com/Wildude/Spring-basics/tree/P2-U9.3_1)
> </details>

> <details>
> <summary><strong>Chapter 10: Implementing REST services</strong></summary>
>
> > * [10.1 Using REST services to exchange data between apps](https://github.com/Wildude/Spring-basics/tree/P2-U10) 
> > * [10.2 Implementing a REST endpoint](https://github.com/Wildude/Spring-basics/tree/P2-U10.2)
> > * [10.3 Managing the HTTP response](https://github.com/Wildude/Spring-basics/tree/P2-U10.3)
> >     * [10.3.1 Sending objects as a response body](https://github.com/Wildude/Spring-basics/tree/P2-U10.3.1)
> >     * [10.3.2 Setting the response status and headers](https://github.com/Wildude/Spring-basics/tree/P2-U10.3.2)
> >     * [10.3.3 Managing exceptions at the endpoint level](https://github.com/Wildude/Spring-basics/tree/P2-U10.3.3_1)
> > * [10.4 Using a request body to get data from the client](https://github.com/Wildude/Spring-basics/tree/P2-U10.4)
> </details>

> <details>
> <summary><strong>Chapter 11: Consuming REST endpoints</strong></summary>
>
> > * [11.1 Calling REST endpoints using Spring Cloud OpenFeign](https://github.com/Wildude/Spring-basics/tree/P2-U11.1) 
> > * [11.2 Calling REST endpoints using RestTemplate](https://github.com/Wildude/Spring-basics/tree/P2-U11.2)
> > * [11.3 Calling REST endpoints using WebClient](https://github.com/Wildude/Spring-basics/tree/P2-U11.3)
> </details>

> <details>
> <summary><strong>Chapter 12: Using data sources in Spring apps</strong></summary>
>
> > * [12.1 What a data source is](https://github.com/Wildude/Spring-basics/tree/P2-U12) 
> > * [12.2 Using JdbcTemplate to work with persisted data](https://github.com/Wildude/Spring-basics/tree/P2-U12.2)
> > * [12.3 Customizing the configuration of the data source](https://github.com/Wildude/Spring-basics/tree/P2-U12.3)
> >     * [12.3.1 Defining the data source in the application properties file](https://github.com/Wildude/Spring-basics/tree/P2-U12.3.1)
> >     * [12.3.2 Using a custom DataSource bean](https://github.com/Wildude/Spring-basics/tree/P2-U12.3.2)
> </details>

> <details>
> <summary><strong>Chapter 13: Using transactions in Spring apps</strong></summary>
>
> > * [13.1 Transactions](https://github.com/Wildude/Spring-basics/tree/P2-U13) 
> > * [13.2 How transactions work in Spring](https://github.com/Wildude/Spring-basics/tree/P2-U13.2)
> > * [13.3 Using transactions in Spring apps](https://github.com/Wildude/Spring-basics/tree/P2-U13.3_1)
> </details>

> <details>
> <summary><strong>Chapter 14: Implementing data persistence with Spring Data</strong></summary>
>
> > * [14.1 What Spring Data is](https://github.com/Wildude/Spring-basics/tree/P2-U14) 
> > * [14.2 How Spring Data works](https://github.com/Wildude/Spring-basics/tree/P2-U14.2)
> > * [14.3 Using Spring Data JDBC](https://github.com/Wildude/Spring-basics/tree/P2-U14.3)
> </details>

> <details>
> <summary><strong>Chapter 15: Testing your Spring app</strong></summary>
>
> > * [15.1 Writing correctly implemented tests](https://github.com/Wildude/Spring-basics/tree/P2-U15.1) 
> > * [15.2 Implementing tests in Spring apps](https://github.com/Wildude/Spring-basics/tree/P2-U15.2)
> >     * [15.2.1 Implementing unit tests](https://github.com/Wildude/Spring-basics/tree/P2-U15.2.1_1)
> >     * [15.2.2 Implementing integration tests](https://github.com/Wildude/Spring-basics/tree/P2-U15.2.2)
> </details>

</details>
