package com.example.springbootstarter.practice1;

public class TransactionService {
    PaymentProcessor paymentProcessor;
    public TransactionService(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public void transact(Transaction transaction) {
        System.out.println("Paying Rs. "+ transaction.getAmount());
        transaction.setTransactionId(paymentProcessor.getPaymentType() + " - " + transaction.getTransactionId());
        paymentProcessor.process(transaction);
    }
}
