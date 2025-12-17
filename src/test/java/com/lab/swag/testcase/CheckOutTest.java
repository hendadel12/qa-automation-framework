package com.lab.swag.testcase;

import com.lab.swag.base.BaseTest;
import com.lab.swag.pages.LoginPage;
import com.lab.swag.utils.ConfigUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckOutTest extends BaseTest {
    @Test
    public void shouldBeAbleToCheckOutSuccessfully() {
        LoginPage loginPage = new LoginPage(driver);

        boolean displayedOfSuccessMessage =
                loginPage
                        .load()
                        .login(ConfigUtils.getInstance().getEmail(), ConfigUtils.getInstance().getPassword())
                        .clickOnAddCardToCard()
                        .putDetails("hend", "hendadel@gmail.com", "hend", "hendadelmoner@gmail.com")
                        .clickOnAddToCartWithOutAnyDetails()
                                .successMessageIsDisplayed();
        Assert.assertTrue(displayedOfSuccessMessage);


    }

    @Test
    public void shouldAppearTheErrorMessageWhenClickOnAddTOCartWithOutEnterAnyDetails() {
        LoginPage loginPage = new LoginPage(driver);

        boolean errorMessageDisplayed =
                loginPage
                        .load()
                        .login("hendadelmoner@gmail.com", "123456789")
                        .clickOnAddCardToCard()
                        .clickOnAddToCartWithOutAnyDetails()
                                .errorMessageIsDisplayed();
        Assert.assertTrue(errorMessageDisplayed );




    }


@Test
    public void shouldBeAbleToCheckOutSuccess(){
    LoginPage loginPage = new LoginPage(driver);

    boolean thanksMessageDisplay=

            loginPage
                    .load()
                    .login("hendadelmoner@gmail.com","123456789")
                    .clickOnAddCardToCard()
                    .putDetails("hend","hendadel@gmail.com","hend","hendadelmoner@gmail.com")
                    .clickOnAddToCartToRedirectShoppingCart()
                    .ClickOnShoppingCart()
                    .clickOnCheckBox()
                    .ClickOnCheckOutButton()
                    .clickOnContinueSubmit1()
                    .clickOnContinueSubmit2()
                    .clickOnContinueSubmit3()
                    .clickOnContinueSubmit4()
                    .MessageDisplayed();
    Assert.assertTrue(thanksMessageDisplay);


}


}
