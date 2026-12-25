package com.example.springbootstarter.practice1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

import static com.example.springbootstarter.practice1.PaymentType.CARD;
import static com.example.springbootstarter.practice1.PaymentType.UPI;

@Controller
@RequestMapping("/transact")
public class TransactionController {

    @Autowired
    @Qualifier("upiTransactionService")
    TransactionService upiTransactionService;

    @Autowired
    @Qualifier("cardTransactionService")
    TransactionService cardTransactionService;

    @GetMapping("/{paymentType}")
    public ResponseEntity<String> transact(@PathVariable String paymentType, @RequestParam double amount) {
        Transaction transaction = new Transaction();
        transaction.setAmount(amount);
        transaction.setTransactionId(UUID.randomUUID().toString());
        if (UPI.name().equals(paymentType)) {
            upiTransactionService.transact(transaction);
        } else if (CARD.name().equals(paymentType)) {
            cardTransactionService.transact(transaction);
        }
        return ResponseEntity.ok("Transaction Status : " + transaction.getStatus() + ". Transaction ID : " + transaction.getTransactionId());
    }
}
