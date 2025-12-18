package com.solvd.banking.tests;

import com.solvd.banking.logic.LoyaltyPoints;
import org.testng.Assert;
import org.testng.annotations.*;

public class LoyaltyTests extends BaseBankingTest {

    LoyaltyPoints lp = new LoyaltyPoints();

    @Test
    public void t1(){
        lp.addPoints(100);
        Assert.assertEquals(lp.getTier(), "SILVER", "Should be SILVER");
    }

    @Test(groups="VIP")
    public void t2(){
        lp.addPoints(2000);
        Assert.assertEquals(lp.getTier(), "GOLD", "Should be GOLD");
    }

    @Test
    public void t3(){
        Assert.assertEquals(lp.getPoints(), 2100, "Should be 2100");
    }

    @Test(groups="VIP")
    public void t4(){
        lp.addPoints(500);
        Assert.assertNotNull(lp.getPoints(), "Should not be null");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void t5(){
        lp.addPoints(-50);
    }
}
