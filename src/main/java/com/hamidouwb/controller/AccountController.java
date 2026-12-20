package com.hamidouwb.controller;
import com.hamidouwb.models.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class AccountController {
    private List<Customer> customers;
    private List<Account> accounts;

    public AccountController() {
        this.customers = new ArrayList<Customer>();
        this.accounts = new ArrayList<Account>();
    }

    public Customer createCustomer(String name, String address, String type) {
        Customer newCustomer = null;

        if (Objects.equals(type, "person")) {
            newCustomer = new Person(name, address);
        } else if (Objects.equals(type, "company")) {
            newCustomer = new Company(name, address);
        }

        if (newCustomer != null) {
            customers.add(newCustomer);
        }
        return newCustomer;
    }

    public Account createAccount(Customer customer, String type) {
        Account newAccount = null;

        if (Objects.equals(type, "checking")) {
            newAccount = new CheckingAccount();
        } else if (Objects.equals(type, "savings")) {
            newAccount = new SavingsAccount();
        }

        if (newAccount != null) {
            customer.addAccount(newAccount);
            accounts.add(newAccount);
        }
        return newAccount;
    }

    public void removeCustomer(Customer customer) {
        // Works only because I remove customer before Account.
        customers.removeIf(cust -> cust.getCUSTOMER_ID() == customer.getCUSTOMER_ID());
        for (Account acc : customer.getAccounts()) removeAccount(acc);
    }

    public void removeAccount(Account account) {
        accounts.removeIf(acc -> acc.getACCOUNT_ID() == account.getACCOUNT_ID());
        for (Customer cust : customers) {
            cust.getAccounts().removeIf(acc -> acc.getACCOUNT_ID() == account.getACCOUNT_ID());
        }
    }

    // -- Getters - Setters

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }

}