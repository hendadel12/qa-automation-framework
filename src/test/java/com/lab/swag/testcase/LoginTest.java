package com.lab.swag.testcase;

import com.lab.swag.base.BaseTest;
import com.lab.swag.pages.LoginPage;
import com.lab.swag.utils.ConfigUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test
    public void ShouldBeAbleTOLoginWithEmailAndPassword(){
        LoginPage loginPage = new LoginPage(driver);
        boolean isLogoDisplayed=
                loginPage
                        .load()
                        .login(ConfigUtils.getInstance().getEmail(), ConfigUtils.getInstance().getPassword())
                        .isHomeMessageDisplayed();
        Assert.assertTrue(isLogoDisplayed);
    }
}
