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
    public ResponseEntity<?> makePayment() {
        try {
            PaymentDetails paymentDetails = paymentService.processPayment();
            return ResponseEntity
            .status(HttpStatus.ACCEPTED)
            .body(paymentDetails);
        }
        // NotEnoughMoneyException caught
        catch (RuntimeException exception) {

            ErrorDetails errorDetails = new ErrorDetails();
            errorDetails.setMessage("Not enough Money to make payment");
            return ResponseEntity
            .badRequest()
            .body(errorDetails);
        }
    }
    
}
