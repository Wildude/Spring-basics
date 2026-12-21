package com.example.bsx.proxy;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import com.example.bsx.model.Payment;

import reactor.core.publisher.Mono;

@Component
public class PaymentsProxy {
    // inject value from property-name variable
    @Value ("${name.service.url}")
    private String paymentServiceUrl;

    private final WebClient webClient;
    
    public PaymentsProxy(WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<Payment> createPayment(
        String requestId,
        Payment payment
    ){
        return webClient.post()
        .uri(paymentServiceUrl + "/payment")
        .header("requestId", requestId)
        .body(Mono.just(payment), Payment.class)
        .retrieve()
        .bodyToMono(Payment.class);
    }
}
