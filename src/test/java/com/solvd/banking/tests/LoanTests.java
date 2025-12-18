package com.solvd.banking.tests;

import com.solvd.banking.logic.LoanCalculator;
import org.testng.Assert;
import org.testng.annotations.*;

public class LoanTests extends BaseBankingTest {

    LoanCalculator lc = new LoanCalculator();

    @Test
    public void t1(){
        Assert.assertTrue(lc.isEligible(700), "Must be more than 650");
    }

    @Test
    public void t2(){
        Assert.assertFalse(lc.isEligible(500), "Must be less than or equal to 650");
    }

    @Test
    public void t3(){
        Assert.assertEquals(lc.calcMonthly(1200, 0), 100.0, "Incorrect monthly payment");
    }

    @Test
    public void t4(){
        Assert.assertTrue(lc.calcMonthly(1000, 0.1) > 80, "Incorrect monthly payment");
    }

    @Test public void t5(){
        Assert.assertNotNull(lc.calcMonthly(5000, 0.05), "Monthly payment is null");
    }
}
