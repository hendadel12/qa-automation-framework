package com.lab.swag.testcase;

import com.lab.swag.base.BaseTest;
import com.lab.swag.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {

    @Test
    public void ShouldBeAbleToRegistrationSuccessfully(){
        LoginPage loginPage = new LoginPage(driver);
      boolean completedRegisterMessage=
              loginPage
                .load()
                .clickOnRegisterPage()
                .clickOnGenderButton()
                .registrationInput("hend2","adel2","hendade@gmail.com","123456789","123456789")
                      .displayedOfReg();
        Assert.assertTrue(completedRegisterMessage);


    }





}
