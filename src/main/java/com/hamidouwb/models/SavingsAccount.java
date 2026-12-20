package com.hamidouwb.models;

public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount() {
        super();
    }

    @Override
    public double withdraw(double amount) {
        double newBalance = balance - amount;

        if(newBalance < 0) {
            return 0.0;
        }

        balance = newBalance;
        return amount;
    }

    public void addInterest() {
        balance += balance * interestRate / 100;
    }

    // Getters - Setters

    public double getInterestRate() {
        return interestRate;
    }
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }


}

