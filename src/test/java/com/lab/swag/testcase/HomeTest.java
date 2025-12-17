package com.lab.swag.testcase;

import com.lab.swag.base.BaseTest;
import com.lab.swag.pages.LoginPage;
import org.testng.annotations.Test;

public class HomeTest extends BaseTest {
    @Test

    public void ShouldBeAbleToSearchSuccessfully(){
        LoginPage loginPage = new LoginPage(driver);

    }
}
