package com.example.springbootstarter.practice1;

public interface PaymentProcessor {
    void process(Transaction transaction);
    PaymentType getPaymentType();
}
