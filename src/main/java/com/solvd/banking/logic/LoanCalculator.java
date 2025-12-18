package com.solvd.banking.logic;

public class LoanCalculator {

    public double calcMonthly(double principal, double rate){
        return (principal * (1 + rate)) / 12;
    }

    public boolean isEligible(int creditScore){
        return creditScore > 650;
    }
}
