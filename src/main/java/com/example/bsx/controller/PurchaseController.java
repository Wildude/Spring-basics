package com.example.bsx.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bsx.model.Purchase;
import com.example.bsx.repository.PurchaseRepository;

@RestController
@RequestMapping ("/purchase")
public class PurchaseController {
    // auto-wire
    private final PurchaseRepository purchaseRepository;
    public PurchaseController(PurchaseRepository purchaseRepository) {
        this.purchaseRepository = purchaseRepository;
    }
    // add a record to purchase table
    @PostMapping 
    public void storePurchase(
        @RequestBody Purchase purchase
    ) {
        purchaseRepository.storePurchase(purchase);
    }
    // get all records from purchase table
    @GetMapping
    public List<Purchase> findPurchases() {
        return purchaseRepository.findAllPurchases();
    }
}
