package com.solvd.banking.tests;

import com.solvd.banking.logic.CurrencyConverter;
import org.testng.Assert;
import org.testng.annotations.*;

public class CurrencyTests extends BaseBankingTest {
    CurrencyConverter cc = new CurrencyConverter();
    @Test
    public void t1(){
        Assert.assertEquals(cc.toUsd(100), 100 * 1.1, "USD conversion failed");
    }

    @Test
    public void t2(){
        Assert.assertEquals(cc.toEur(100), 90.0, "EUR conversion failed");
    }

    @Test
    public void t3(){
        Assert.assertTrue(cc.toUsd(1) > 1, "USD conversion failed");
    }

    @Test
    public void t4(){
        Assert.assertTrue(cc.toEur(1) < 1, "EUR conversion failed");
    }

    @Test public void t5(){
        Assert.assertEquals(cc.toUsd(0), 0.0, "USD conversion failed");
    }
}
