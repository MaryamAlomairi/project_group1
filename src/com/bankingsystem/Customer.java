package com.bankingsystem;

import java.io.Serializable;

public class Customer implements Serializable {

    private int customerId;
    private String customerName;
    private String gender;
    private String mobileNumber;

    public Customer(int customerId, String customerName,
                    String gender, String mobileNumber) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.gender = gender;
        this.mobileNumber = mobileNumber;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getGender() {
        return gender;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    @Override
    public String toString() {
        return customerId + "," + customerName + "," +
               gender + "," + mobileNumber;
    }
}
