# Spring Basics learning
# P2: Implementation  

## U11: Consuming REST endpoints
**11.2 Using RestTemplate**  
RestTemplate is being put to sleep not because it’s not working properly, But as
apps evolved, they start to need more capabilities that aren’t easy to implement with RestTemplate, such
as the following:
- Calling the endpoints both synchronously and asynchronously
- Writing less code and treating fewer exceptions (eliminate boilerplate code)
- Retrying call executions and implementing fallback operations (logic performed when the app can’t execute a REST call for any reason)

> Steps:  
1. Define the HTTP headers by creating and configuring an HttpHeaders
instance.
2. Create an HttpEntity instance that represents the request data (headers and
body).
3. Send the HTTP call using the `exchange()` method and get the HTTP response.

> now see [PaymentsProxy](src/main/java/com/example/bsx/proxy/PaymentsProxy.java), which is now a `@Component` class, that implements the `createPayment()` method itself.  

Notice there's no `@PostMapping` on top of the method, instead there's this line that stores the path:  

```String uri = paymentServiceUrl + "/payment";```  

We also refer to the url here:  
```
@Value("${name.service.url}")
private String paymentsServiceUrl;
```
> ⚠ This time, make sure you properly format the url (with http://), as RestTemplate fails otherwise.  
> (always use formatting for consistent results)

The class is injected with a dependency:  
```
private final RestTemplate rest;
public PaymentsProxy(RestTemplate rest) {
    this.rest = rest;
}
```
You define the `@RequestHeader` to be sent by:
```
HttpHeaders headers = new HttpHeaders();
headers.add("requestId", requestId);
```
And the `@ResponseEntity` by:  
```
HttpEntity<Payment> httpEntity =
new HttpEntity<>(payment, headers);

ResponseEntity<Payment> response =
rest.exchange(uri,
HttpMethod.POST,
httpEntity,
Payment.class);

return response.getBody();
```

> ℹ notice that:  
> The only files changed are:  
> [PaymentsProxy](src/main/java/com/example/bsx/proxy/PaymentsProxy.java), since it now uses RestTemplate.  
> [WebConfig2](src/main/java/com/example/bsx/config/WebConfig2.java), to add `PaymentsProxy` and `RestTemplate` as bean.   
> And [application.properties](src/main/resources/application.properties), to add url formatting.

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

