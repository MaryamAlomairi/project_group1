package com.bankingsystem;

import java.io.Serializable;

public abstract class Account implements Serializable {

    protected long accountNumber;
    protected double balance;
    protected Customer customer;

    public Account(long accountNumber, double balance, Customer customer) {

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.customer = customer;
    }

    public void deposit(double amount) {

        if(amount <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be positive");
        }

        balance += amount;
    }

    public abstract void withdraw(double amount);

    public void displayDetails() {

        System.out.println("Account Number : "+ accountNumber);

        System.out.println("Customer Name : " + customer.getCustomerName());

        System.out.println("Account Type : " + this.getClass().getSimpleName());

        System.out.println("Balance : "+ balance);
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public Customer getCustomer() {
        return customer;
    }
}