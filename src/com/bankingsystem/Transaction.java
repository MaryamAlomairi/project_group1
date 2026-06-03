package com.bankingsystem;

import java.io.Serializable;

public class Transaction implements Serializable {

    private int transactionId;
    private long accountNumber;
    private String transactionType;
    private double amount;

    public Transaction(int transactionId,
                       long accountNumber,
                       String transactionType,
                       double amount) {

        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {

        return transactionId + "," +
               accountNumber + "," +
               transactionType + "," +
               amount;
    }
}