package com.example.bsx.controller;

import java.util.UUID;
import java.util.logging.Logger;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.bsx.model.Payment;
import com.example.bsx.proxy.PaymentsProxy;

import reactor.core.publisher.Mono;

@RestController
public class PaymentsController2 {
    private Logger logger = Logger.getLogger(PaymentsController2.class.getName());
    // auto-wire
    private PaymentsProxy paymentsProxy;

    public PaymentsController2(PaymentsProxy paymentsProxy) {
        this.paymentsProxy = paymentsProxy;
    }
    @PostMapping ("/payment")
    public Mono<Payment> createPayment(
        @RequestBody Payment payment
    ){
        String requestId = UUID.randomUUID().toString();
        logger.info(" Sending payment: " + payment.getAmount() + " with request with id: " + 
        requestId );
        return paymentsProxy.createPayment(requestId, payment);
    }
}
