package com.solvd.banking.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestReportListener implements ITestListener {
    public void onTestStart(ITestResult r){
        System.out.println(">> Running: " + r.getName());
    }

    public void onTestSuccess(ITestResult r){
        System.out.println(">> PASS: " + r.getName());
    }

    public void onTestFailure(ITestResult r){
        System.out.println(">> FAIL: " + r.getName());
    }
}
