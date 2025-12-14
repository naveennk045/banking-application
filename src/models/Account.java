package models;

import models.enums.AccountType;

public class Account {
    private static long accountCounter = 1000;
    private final String id;
    private final String accountNumber;
    private final AccountType accountType;
    private double balance;

    public Account(AccountType accountType, double initialBalance) {
        this.id = String.valueOf(++accountCounter);
        this.accountNumber = "ACC" + this.id;
        this.accountType = accountType;
        this.balance = initialBalance;
    }

    public String getId() { return id; }
    public String getAccountNumber() { return accountNumber; }
    public AccountType getAccountType() { return accountType; }

    public double getBalance() { return balance; }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
