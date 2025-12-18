package com.solvd.banking.logic;

public class CurrencyConverter {

    public double toUsd(double eur){
        return eur * 1.1;
    }

    public double toEur(double usd){
        return usd * 0.9;
    }
}
