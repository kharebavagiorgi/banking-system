package com.solvd.banking.tests;

import com.solvd.banking.logic.AccountManager;
import org.testng.Assert;
import org.testng.annotations.*;

public class AccountTests extends BaseBankingTest {

    AccountManager am = new AccountManager();

    @Test
    public void t1(){
        Assert.assertEquals(am.deposit(100), 1100.0, "Deposit failed, Should be 1100.0");
    }

    @Test
    public void t2(){
        Assert.assertTrue(am.withdraw(500), "Withdraw failed, Should be true");
    }

    @Test
    public void t3(){
        Assert.assertFalse(am.withdraw(2000), "Withdraw failed, Should be false, not enough money");
    }

    @Test
    public void t4(){
        Assert.assertNotNull(am.getBalance(), "Balance is null");
    }

    @Test
    public void t5(){
        am.deposit(0);
        Assert.assertEquals(am.getBalance(), 600, "Balance should be 600.0 after deposit of 0");
    }
}
