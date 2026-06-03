package com.bankingsystem;

public class SavingsAccount extends Account {

    private static final double MIN_BALANCE = 1000;

    public SavingsAccount(long accountNumber,
                          double balance,
                          Customer customer) {
        super(accountNumber, balance, customer);
    }

    @Override
    public void withdraw(double amount) {

        if(balance - amount >= MIN_BALANCE) {
            balance -= amount;
        } else {
            throw new IllegalArgumentException(
                    "Minimum balance should remain 1000");
        }
    }
}