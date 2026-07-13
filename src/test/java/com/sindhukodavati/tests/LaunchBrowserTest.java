package com.sindhukodavati.tests;

import com.sindhukodavati.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

//extends -- reuse code
public class LaunchBrowserTest extends BaseTest {



    @Test
    public void launchBrowserTest(){
        System.out.println("Chrome Browser Launched Successfully");
        String actualTitle = driver.getTitle();
        String expectedTitle = "Google";
        Assert.assertEquals(actualTitle, expectedTitle);
        System.out.println("Title Verified Successfully");

    }


}
