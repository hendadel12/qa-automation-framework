package com.lab.swag.testcase;

import com.lab.swag.base.BaseTest;
import com.lab.swag.pages.LoginPage;
import com.lab.swag.utils.ConfigUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchingTest extends BaseTest {
    @Test
    public void verifyTheResultingOfSearching(){
        LoginPage loginPage = new LoginPage(driver);
        String theNameOfItemIsCorrect= loginPage
                .load()
                .login(ConfigUtils.getInstance().getEmail(), ConfigUtils.getInstance().getPassword())
                .searchForAnItem("simple computer")
                .getName();
        Assert.assertTrue(theNameOfItemIsCorrect.equalsIgnoreCase("simple computer"),
                "Expected item name to be 'simple computer' but was '" + theNameOfItemIsCorrect + "'");
    }
}
