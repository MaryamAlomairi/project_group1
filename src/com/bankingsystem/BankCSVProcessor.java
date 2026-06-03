package com.bankingsystem;

import java.io.*;
import java.util.HashMap;

public class BankCSVProcessor {

public static void main(String[] args) {

    HashMap<String, String> accountCustomer = new HashMap<>();
    HashMap<String, String> accountType = new HashMap<>();

    
    try (BufferedReader br =
                 new BufferedReader(
                         new FileReader("accounts.csv"))) {

        String line;

        
        br.readLine(); //Skip header

        while ((line = br.readLine()) != null) { //to read each row

            String[] acc = line.split(",");

            if (acc.length < 3) {
                System.out.println(
                        "Skipping invalid account row: " + line);
                continue;
            }

            String accountNo = acc[0].trim(); 
            String customerName = acc[1].trim();
            String type = acc[2].trim();

            accountCustomer.put(accountNo, customerName);
            accountType.put(accountNo, type);
        }

    } catch (IOException e) {

        System.out.println(
                "Error reading accounts.csv : "
                        + e.getMessage());
        return;
    }

    
    try (
            BufferedReader br =
                    new BufferedReader(
                            new FileReader("transactions.csv"));

            BufferedWriter bw =
                    new BufferedWriter(
                            new FileWriter("statement.csv"))
    ) {

        String line;

        
        br.readLine();

        
        bw.write(
                "TransactionID,AccountNo,CustomerName,AccountType,TransactionType,Amount");
        bw.newLine();

        while ((line = br.readLine()) != null) {

            String[] tx = line.split(",");

            if (tx.length < 4) {

                System.out.println(
                        "Skipping invalid transaction row: "
                                + line);

                continue;
            }

            String transactionId = tx[0].trim();
            String accountNo = tx[1].trim();
            String transactionType = tx[2].trim();
            String amount = tx[3].trim();

            String customerName =
                    accountCustomer.getOrDefault(
                            accountNo,
                            "UNKNOWN");

            String accountTypeValue =
                    accountType.getOrDefault(
                            accountNo,
                            "UNKNOWN");

            bw.write(
                    transactionId + "," +
                    accountNo + "," +
                    customerName + "," +
                    accountTypeValue + "," +
                    transactionType + "," +
                    amount);

            bw.newLine();
        }

        System.out.println(
                "statement.csv generated successfully");

    } catch (IOException e) {

        System.out.println(
                "Error processing transactions : "
                        + e.getMessage());
    }
}


}
