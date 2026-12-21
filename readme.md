# Spring Basics learning
# P2: Implementation  

## U11: Consuming REST endpoints
**11.3 Using WebClient**  
**WebClient** is a tool used in different apps and is built on a methodology we call a __reactive approach__, which is an advanced approach used in __reactive apps__.

> ℹ Use WebClient only if you are writing a reactive app. If the app isn't reactive use OpenFeign instead to not complicate things.  
(As choosing WebClient to implement REST endpoint calls is strongly couped to making your app reactive)  

In a non-reactive app:
- A (single) thread executes a business flow.  
- Multiple tasks compose a business flow, but they are not independent.  
- The same thread executes all the tasks composing a flow.
- So the next thread is blocked and has to wait for another thread to finish before it starts execution.  
- This is a waste especially for threads with independent tasks.

Suppose an banking app where a client has one or more accounts.  
> Scenario: Implement a system component that calculates the total debt of a client. To do this, the system components make a REST call to send a unique ID to the user.

> Steps:  
<a id="step1">1. </a>App receives userId.  
<a id="step2">2. </a>It calls a different service of the system to check if the user has credits with other institutions.  
<a id="step3">3. </a>It calls another service to get the debt for internal credits.  
<a id="step4">4. </a>If the user has external debts, it calls external services to find it out.  
<a id="step5">5. </a>The app sums the debts and returns the values in an HTTP response.

![Scenario flow](image-2.png)  

Any request to another component is an I/O call, which takes some time.  
The app creates a new thread for each request, and this thread executes the steps one by one.  
So, steps [2](#step2), [3](#step3) and [4](#step4) block the thread while waiting to get their respective data, so the next steps have to wait until the previous ones finish.

![non-reactive approach](image-3.png)

We observe two significant issues here:
1. The thread is idle while an I/O call blocks it. Instead of using the thread, we allow it to stay and occupy the app’s memory. We consume resources without gaining any benefit. With such an approach, you could have cases where the app gets 10 requests simultaneously, but all the threads are idle simultaneously
while waiting for details from other systems.
2. Some of the tasks don’t depend on one another. For example, the app could
execute [step 2](#step2) and [step 3](#step3) at the same time. There’s no reason for the app to wait for [step 2](#step2) to end before executing [step 3](#step3). The app just needs, in the end, the result of both to calculate the total debt.

With reactive apps, tasks are independent and multiple threads can collaborate to complete a flow of multiple tasks.  
(instead of a single thread with an atomic flow)  
Using the reactive approach, instead of one thread per request, you can solve multiple requests with fewer threads because the threads don't have to stay idle.  
When blocked on a certain task, the thread leaves it and works on some other unblocked task.  
Technically, in a reactive app, we implement a flow by defining the tasks and the dependencies between them.  
The reactive app specification offers us two components:
- the **producer** and 
- the **subscriber** to implement the dependencies between tasks.

A task returns a producer to allow other tasks to "subscribe to" it, marking the
dependency they have on the task. A task uses a subscriber to attach to a producer of
another task and consume that task’s result once it ends.

![reactive approach](image-4.png)

Instead of being steps on a timeline, the tasks are independent of any thread and declare their dependencies.  
> i.e Task to Steps =   
{ 
    (A, [5](#step5)), 
    (B, [4](#step4)), 
    (C, [2](#step2)), 
    (D, [3](#step3)) 
}

Multiple threads can execute these tasks, and no thread has to wait for a task when an I/O communication blocks it. It can begin executing another task.  
Moreover, tasks independent on one another can execute simultaneously, which helps make the app more performant.   
i.e Tasks C and D (steps [2](#step2) and [3](#step3))  

Inorder to use WebClient, we need to add the dependency starter tag in [pom.xml](pom.xml):  
```
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-webflux</artifactId>
</dependency>
```
To call the REST endpoint, add `Webclient` as a `@Bean` in your [config](src/main/java/com/example/bsx/config/WebConfig2.java) file:   
```
@Bean
public WebClient webClient() {
return WebClient
.builder()
.build();
}
```

> now see [PaymentsProxy](src/main/java/com/example/bsx/proxy/PaymentsProxy.java), a `@Component` class, that implements `createPayment()` method.  

The logic is similar to RestTemplate.   
1. You take the base URL from the properties file:
```
@Value("${name.service.url}")
private String paymentsServiceUrl;
```
2. Specify the HTTP method, headers, and body
3. And execute the call. 
```
// autowire WebClient
public Mono<Payment> createPayment(
String requestId,
Payment payment) {
    return webClient.post()
    .uri(url + "/payment")
    .header("requestId", requestId)
    .body(Mono.just(payment), Payment.class)
    .retrieve()
    .bodyToMono(Payment.class);
}
```
In our demonstration, we use a class named `Mono`, which defines a producer.   
The method performing the call doesn’t get the
input directly. Instead, we send a Mono. This way, we can create an independent task
that provides the request body value. The WebClient subscribed to this task becomes
dependent on it.  
The method also doesn’t return a value directly, it returns a Mono, allowing
another functionality to subscribe to it. This way, the app builds the flow, not by chaining them on a thread, but by linking the dependencies between tasks through producers and consumers.

![reactive task chain](image-5.png)

> ℹ notice that:  
> The files changed are:  
> [PaymentsProxy](src/main/java/com/example/bsx/proxy/PaymentsProxy.java), since it now uses WebClient.  
> [WebConfig2](src/main/java/com/example/bsx/config/WebConfig2.java), to add `PaymentsProxy` and `RestTemplate` as bean.   
> And [PaymentsController2](src/main/java/com/example/bsx/controller/PaymentsController2.java) to return `Mono<Payment>`.

> Run both projects and open a terminal and run:  
```
curl -X POST localhost:8081/payment -H "Content-type: application/json" -d "{\"amount\":1000}"
```
> This is a call to app2, which consumes the endpoint `makePayment()` in app1's [PaymentsController](src/main/java/com/example/bsx/controller/PaymentsController.java).

> In the terminal corresponding to `MainWeb` (app1 or `PaymentService`) You should see a console output like:
```
Received request with id: 5fc19a51-94bb-49c4-832c-8fedfa8e1a5f amount: 1000.0
```
> you can also consume the endpoint directly:    
```
curl -X POST localhost:8080/payment -H "Content-type: application/json" -H "requestId: 123" -d "{\"amount\":100}"
```

