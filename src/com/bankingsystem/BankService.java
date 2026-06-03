package com.bankingsystem;

import java.io.*;
import java.util.ArrayList;

public class BankService {

    private ArrayList<Account> accounts;
    private ArrayList<Customer> customers;
    private ArrayList<Transaction> transactions;

    public BankService() {
        accounts = new ArrayList<>();
        customers = new ArrayList<>();
        transactions = new ArrayList<>();
    }

   

    public void addCustomer(Customer customer) {
        customers.add(customer);
        saveCustomers();
    }

    public Customer searchCustomer(int id) {

        for (Customer c : customers) {
            if (c.getCustomerId() == id) {
                return c;
            }
        }

        return null;
    }

    

    public void addAccount(Account account) {
        accounts.add(account);
        saveAccounts();
    }

    public Account findAccount(long accountNumber) {

        for (Account account : accounts) {

            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        return null;
    }

    

    public void deposit(long accountNumber, double amount) {

        Account account = findAccount(accountNumber);

        if (account != null) {

            account.deposit(amount);

            transactions.add(
                    new Transaction(
                            transactions.size() + 1,
                            accountNumber,
                            "Deposit",
                            amount));

            saveTransactions();

        } else {
            System.out.println("Account Not Found");
        }
    }

    

    public void withdraw(long accountNumber, double amount) {

        Account account = findAccount(accountNumber);

        if (account != null) {

            account.withdraw(amount);

            transactions.add(
                    new Transaction(
                            transactions.size() + 1,
                            accountNumber,
                            "Withdraw",
                            amount));

            saveTransactions();

        } else {
            System.out.println("Account Not Found");
        }
    }

    

    public void displayAccount(long accountNumber) {

        Account account = findAccount(accountNumber);

        if (account != null) {
            account.displayDetails();
        } else {
            System.out.println("Account Not Found");
        }
    }

    

    public void miniStatement(long accountNumber) {

        System.out.println("\nMini Statement");

        boolean found = false;

        for (Transaction t : transactions) {

            if (t.getAccountNumber() == accountNumber) {
                System.out.println(t);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No transactions found");
        }
    }

    

    private void saveCustomers() {

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter("customers.csv"))) {

            bw.write("CustomerId,Name,Gender,Mobile");
            bw.newLine();

            for (Customer c : customers) {

                bw.write(
                        c.getCustomerId() + "," +
                        c.getCustomerName() + "," +
                        c.getGender() + "," +
                        c.getMobileNumber());

                bw.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    

    private void saveAccounts() {

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter("accounts.csv"))) {

            bw.write("AccountNo,CustomerName,Type");
            bw.newLine();

            for (Account a : accounts) {

                String type =
                        (a instanceof SavingsAccount)
                                ? "Savings"
                                : "Current";

                bw.write(
                        a.getAccountNumber() + "," +
                        a.getCustomer().getCustomerName() + "," +
                        type);

                bw.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    

    private void saveTransactions() {

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter("transactions.csv"))) {

            bw.write("TransactionID,AccountNo,TransactionType,Amount");
            bw.newLine();

            for (Transaction t : transactions) {

                bw.write(
                        t.getTransactionId() + "," +
                        t.getAccountNumber() + "," +
                        t.getTransactionType() + "," +
                        t.getAmount());

                bw.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    

    public void serializeAccounts() {

        try (ObjectOutputStream out =
                     new ObjectOutputStream(
                             new FileOutputStream("accounts.ser"))) {

            out.writeObject(accounts);

            System.out.println("Accounts Serialized");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public void deserializeAccounts() {

        try (ObjectInputStream in =
                     new ObjectInputStream(
                             new FileInputStream("accounts.ser"))) {

            accounts = (ArrayList<Account>) in.readObject();

            System.out.println("Accounts Loaded");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}