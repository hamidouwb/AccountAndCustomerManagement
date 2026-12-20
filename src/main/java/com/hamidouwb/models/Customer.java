package com.hamidouwb.models;
import java.util.List;
import java.util.ArrayList;

public abstract class Customer {
    private final long CUSTOMER_ID;
    private static long nextCustomerId = 2000000;
    private String name;
    private String address;
    private List<Account> accounts;

    public Customer(String name, String address) {
        this.CUSTOMER_ID = nextCustomerId;
        nextCustomerId += 7;
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<Account>();
    }

    public void addAccount(Account account) {
        this.accounts.add(account);
    }

    public void removeAccount(Account account) {
        accounts.removeIf(acc -> acc.getACCOUNT_ID() == account.getACCOUNT_ID());
    }

    public abstract void chargeAllAccounts(double amount);

    // Getters - Setters
    public long getCUSTOMER_ID() {
        return CUSTOMER_ID;
    }

    public static long getNextCustomerId() {
        return nextCustomerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }

}