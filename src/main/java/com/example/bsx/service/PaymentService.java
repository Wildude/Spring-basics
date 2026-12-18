package com.example.bsx.service;

import org.springframework.stereotype.Service;

import com.example.bsx.Exception.NotEnoughMoneyException;
import com.example.bsx.model.PaymentDetails;

@Service
public class PaymentService {
    public PaymentDetails processPayment() {
        throw new NotEnoughMoneyException();
    }
}
