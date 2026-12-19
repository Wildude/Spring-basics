# Spring Basics learning
# P2: Implementation  

## U11: Consuming REST endpoints
There are 3 ways to call REST endpoints from a Spring app:  
1. __OpenFeign__
2. __RestTemplate__
3. __WebClient__

We use each for the following flow:
1. The client sends [Payment](src/main/java/com/example/bsx/model/Payment.java) (only amount) info into an app (app2) as `@RequestBody`.
2. App2 receives the `Payment` info, and generates a `requestId` and sends it into app1 as `@RequestHeader` along with `Payment` (as `@RequestBody`).
3. App1 receives `requestId` and `Payment`, generates a paymentId and sends back `Payment` as `ResponseEntity`.
4. Now client gets a `ResponseEntity<Payment>` with not only the amount but also paymentId.

![Consuming REST endpoints](image-1.png)
> "your app" backend corresponds to app2, and "PaymentService" backends to app1.

> see [PaymentsController](src/main/java/com/example/bsx/controller/PaymentsController.java) (app1's controller), which has the endpoint `makePayment()` to be consumed by app2.

> For now we only consume the endpoint directly, without using the above capabilities:    
```
curl -X POST localhost:8080/payment -H "Content-type: application/json" -H "requestId: 123" -d "{\"amount\":100}"
```

