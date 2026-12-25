package com.example.springbootstarter.practice1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceConfig {

    @Bean
    TransactionService upiTransactionService(UPIPaymentProcessor paymentProcessor) {
        return new TransactionService(paymentProcessor);
    }

    @Bean
    TransactionService cardTransactionService(CardPaymentProcessor paymentProcessor) {
        return new TransactionService(paymentProcessor);
    }
}
