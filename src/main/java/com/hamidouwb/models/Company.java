package com.hamidouwb.models;

public class Company extends Customer {
    public Company(String name, String address) {
        super(name, address);
    }

    @Override
    public void chargeAllAccounts(double amount) {
        for (Account acc : getAccounts()) {
           if (acc instanceof CheckingAccount) {
               acc.balance -= amount;
           } else if (acc instanceof SavingsAccount){
              acc.balance -= 2 * amount;
           }
        }
    }
}
