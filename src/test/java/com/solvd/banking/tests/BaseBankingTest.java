package com.solvd.banking.tests;

import org.testng.annotations.*;

public class BaseBankingTest {

    @BeforeSuite
    public void bs(){
        System.out.println("--- START SUITE ---");
    }

    @BeforeTest
    public void bt() {
        System.out.println("--- START TEST TAG ---");
    }

    @BeforeClass
    public void bc(){
        System.out.println("Setting up Class...");
    }

    @BeforeMethod
    public void bm() {
        System.out.println("Cleaning session...");
    }

    @BeforeGroups("VIP")
    public void bg(){
        System.out.println("VIP Protocol Active");
    }

    @AfterMethod
    public void am(){
        System.out.println("Teardown Method...");
    }

    @AfterClass
    public void ac(){
        System.out.println("Teardown Class...");
    }

    @AfterGroups("VIP")
    public void ag(){
        System.out.println("VIP Protocol Closed");
    }

    @AfterTest
    public void at() {
        System.out.println("--- END TEST TAG ---");
    }

    @AfterSuite
    public void as() {
        System.out.println("--- END SUITE ---");
    }
}
