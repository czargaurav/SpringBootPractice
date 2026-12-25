package com.example.springbootstarter.practice1;

import org.springframework.stereotype.Component;

import static com.example.springbootstarter.practice1.PaymentType.CARD;

@Component
public class CardPaymentProcessor implements PaymentProcessor{

    public final PaymentType paymentType = CARD;
    @Override
    public void process(Transaction transaction) {
        if(transaction.getAmount() < 0) {
            transaction.setStatus(TransactionStatus.FAIL);
            return;
        }
        System.out.println("Card Payment done");
        transaction.setStatus(TransactionStatus.SUCCESS);
    }

    @Override
    public PaymentType getPaymentType() {
        return paymentType;
    }

}
