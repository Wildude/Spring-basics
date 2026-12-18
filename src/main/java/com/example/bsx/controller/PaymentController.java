package com.example.bsx.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bsx.model.ErrorDetails;
import com.example.bsx.model.PaymentDetails;
import com.example.bsx.service.PaymentService;

@RestController
public class PaymentController {
    // auto-wire as final construct
    private PaymentService paymentService;

    public PaymentController(PaymentService paymentService){
        this.paymentService = paymentService;
    }

    @PostMapping ("/payment")
    public ResponseEntity<PaymentDetails> makePayment() {
        PaymentDetails paymentDetails = paymentService.processPayment();
        return ResponseEntity
        .status(HttpStatus.ACCEPTED)
        .body(paymentDetails);
    }
    
}
