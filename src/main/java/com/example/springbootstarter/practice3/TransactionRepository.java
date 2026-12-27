package com.example.springbootstarter.practice3;

import java.util.*;
import java.util.stream.Collectors;

public class TransactionRepository {
    private final List<Transaction> transactions = new ArrayList<>();
    private final Map<String, Transaction> transactionMap = new HashMap<>();
    private final Set<String> processedTransactionIds = new HashSet<>();

    public void add(Transaction transaction) {
        if(transaction == null
        || transaction.getTransactionId() == null
        || transaction.getAccountId() == null
        || transaction.getAmount() < 0) {
            System.out.println("Invalid Transaction");
            return;
        }
        if(isAlreadyProcessed(transaction.getTransactionId())) {
            System.out.println("Transaction " + transaction.getTransactionId() + " is duplicate");
            return;
        }
        transactions.add(transaction);
        transactionMap.put(transaction.getTransactionId(), transaction);
        processedTransactionIds.add(transaction.getTransactionId());
    }

    public Transaction findById(String transactionId) {
        return transactionMap.get(transactionId);
    }

    public List<Transaction> getAll() {
        return transactions;
    }

    public List<Transaction> getTransactionsByAccount(String accountId) {
        return transactions.stream()
                .filter(transaction -> accountId.equals(transaction.getAccountId()))
                .collect(Collectors.toList());
    }

    public boolean isAlreadyProcessed(String transactionId) {
        return processedTransactionIds.contains(transactionId);
    }
}
