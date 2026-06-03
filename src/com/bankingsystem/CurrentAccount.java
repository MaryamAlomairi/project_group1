package com.bankingsystem;

public class CurrentAccount extends Account {

    private static final double OVERDRAFT = 5000;

    public CurrentAccount(long accountNumber,
                          double balance,
                          Customer customer) {
        super(accountNumber, balance, customer);
    }

    @Override
    public void withdraw(double amount) {

        if(balance + OVERDRAFT >= amount) {
            balance -= amount;
        } else {
            throw new IllegalArgumentException(
                    "Overdraft limit exceeded");
        }
    }
}
