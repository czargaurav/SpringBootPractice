package com.example.springbootstarter.practice1;

import org.springframework.stereotype.Component;

import static com.example.springbootstarter.practice1.PaymentType.UPI;

@Component
public class UPIPaymentProcessor implements PaymentProcessor{

    public PaymentType paymentType = UPI;
    @Override
    public void process(Transaction transaction) {
        if(transaction.getAmount() < 0) {
            transaction.setStatus(TransactionStatus.FAIL);
            return;
        }
        System.out.println("UPI Payment done");
        transaction.setStatus(TransactionStatus.SUCCESS);
    }

    @Override
    public PaymentType getPaymentType() {
        return paymentType;
    }
}
