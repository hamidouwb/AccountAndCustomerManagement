package com.hamidouwb.models;

public abstract class Account {
    private final long ACCOUNT_ID;
    private static long nextAccountId = 1_000;
    protected double balance;

    public Account() {
        this.ACCOUNT_ID = nextAccountId;
        nextAccountId += 5;
    }

    public double withdraw(double amount) {
        this.balance -= amount;
        return amount;
    }

    public void deposit(double amount) {
        this.balance += amount;
    }

    public void correctBalance(double amount) {
        this.balance = amount;
    }


    // Getters Setters
    public long getACCOUNT_ID() {
        return ACCOUNT_ID;
    }

    public static long getNextAccountId() {
        return nextAccountId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

}
