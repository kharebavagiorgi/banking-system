package com.solvd.banking.tests;

import com.solvd.banking.logic.UserAuth;
import org.testng.annotations.*;
import org.testng.Assert;

public class AuthTests extends BaseBankingTest {

    UserAuth auth = new UserAuth();

    @Test
    public void t1(){
        Assert.assertTrue(auth.login("admin", "1234"), "Login failed");
    }

    @Test
    public void t2(){
        Assert.assertFalse(auth.login("user", "pass"), "Login failed");
    }

    @Test
    public void t3(){
        Assert.assertEquals(auth.getRole("admin"), "SUPER_USER", "Role is not SUPER_USER");
    }

    @Test
    public void t4(){
        Assert.assertEquals(auth.getRole("bob"), "GUEST", "Role is not GUEST");
    }

    @Test
    public void t5(){
        Assert.assertNotEquals(auth.getRole("admin"), "GUEST", "Role is GUEST");
    }
}
