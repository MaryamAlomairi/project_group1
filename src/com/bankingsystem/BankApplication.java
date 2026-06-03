package com.bankingsystem;

import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankService bank = new BankService();

        while (true) {

            System.out.println("\n BANK MENU ");
            System.out.println("1. Create Customer");
            System.out.println("2. Create Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Display Account");
            System.out.println("6. Mini Statement");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Customer ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Gender: ");
                    String gender = sc.nextLine();

                    System.out.print("Mobile: ");
                    String mobile = sc.nextLine();

                    Customer customer =
                            new Customer(id, name, gender, mobile);

                    bank.addCustomer(customer);

                    System.out.println("Customer Created");
                    break;

                case 2:

                    System.out.print("Customer ID: ");
                    int custId = sc.nextInt();

                    Customer c =
                            bank.searchCustomer(custId);

                    if (c == null) {
                        System.out.println("Customer Not Found");
                        break;
                    }

                    System.out.print("Account Number: ");
                    long accNo = sc.nextLong();

                    System.out.print("Opening Balance: ");
                    double balance = sc.nextDouble();

                    System.out.print("Account Type (S/C): ");
                    char type = sc.next().charAt(0);

                    if (type == 'S' || type == 's') {

                        bank.addAccount(
                                new SavingsAccount(
                                        accNo,
                                        balance,
                                        c));
                    } else {

                        bank.addAccount(
                                new CurrentAccount(
                                        accNo,
                                        balance,
                                        c));
                    }

                    System.out.println("Account Created");
                    break;

                case 3:

                    System.out.print("Account Number: ");
                    long depAcc = sc.nextLong();

                    System.out.print("Amount: ");
                    double depAmt = sc.nextDouble();

                    bank.deposit(depAcc, depAmt);

                    System.out.println("Deposit Successful");
                    break;

                case 4:

                    System.out.print("Account Number: ");
                    long withAcc = sc.nextLong();

                    System.out.print("Amount: ");
                    double withAmt = sc.nextDouble();

                    bank.withdraw(withAcc, withAmt);

                    System.out.println("Withdrawal Successful");
                    break;

                case 5:

                    System.out.print("Account Number: ");
                    bank.displayAccount(sc.nextLong());
                    break;

                case 6:

                    System.out.print("Account Number: ");
                    bank.miniStatement(sc.nextLong());
                    break;

                case 7:

                    System.out.println("Thank You");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}