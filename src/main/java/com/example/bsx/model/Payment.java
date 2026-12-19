package com.example.bsx.model;

public class Payment {
    private double amount;
    private String id;

    public void setAmount (double amount) {
        this.amount = amount;
    }
    public double getAmount() {
        return this.amount;
    }

    public void setId(String id) {
        this.id = id;
    }
    public String getId() {
        return this.id;
    }
}
