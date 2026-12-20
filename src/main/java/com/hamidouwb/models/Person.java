package com.hamidouwb.models;

public class Person extends Customer {
    public Person(String name, String address) {
        super(name, address);
    }

    @Override
    public void chargeAllAccounts(double amount) {
        for (Account acc: getAccounts()) {
            acc.balance -= amount;
        }
    }
}
