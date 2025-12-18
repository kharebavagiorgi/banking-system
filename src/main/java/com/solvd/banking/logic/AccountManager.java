package com.solvd.banking.logic;

public class AccountManager {

    private double balance = 1000;

    public double deposit(double amt){
        if(amt > 0){
            balance += amt;
        }
        return balance;
    }

    public boolean withdraw(double amt){
        if(amt <= balance){
            balance -= amt;
            return true;
        }
        return false;
    }

    public double getBalance() { return balance; }
}