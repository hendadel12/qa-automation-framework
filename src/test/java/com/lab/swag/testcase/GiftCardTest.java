package com.lab.swag.testcase;

import com.lab.swag.base.BaseTest;
import com.lab.swag.pages.LoginPage;
import com.lab.swag.utils.ConfigUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GiftCardTest extends BaseTest {

    @Test
    public void verifyAddingTOCArtSuccessfully() {
        LoginPage loginPage = new LoginPage(driver);

        boolean isGiftCardDisplayed =
                loginPage
                        .load()
                        .login("hendadelmoner@gmail.com", "123456789")
                        .clickOnAddCardToCard()
                        .giftCardNameDisplayed();

        Assert.assertTrue(isGiftCardDisplayed);
    }

    @Test
    public void verifyIncreasingTheNumberOfQty(){
        LoginPage loginPage = new LoginPage(driver);
        String numberOfQtyChanged =
                loginPage
                        .load()
                        .login(ConfigUtils.getInstance().getEmail(), ConfigUtils.getInstance().getPassword())
                        .clickOnAddCardToCard()
                        .changeQtyOfGiftCard("5")
                        .getQtyValue();
        Assert.assertEquals(numberOfQtyChanged, "5");

    }


    @Test
    public void verifyDisplayingOfErrorMessage(){
        LoginPage loginPage= new LoginPage(driver);
        boolean errorMessageDisplayed=
                loginPage
                        .load()
                        .login(ConfigUtils.getInstance().getEmail(), ConfigUtils.getInstance().getPassword())
                        .clickOnAddCardToCard()
                        .clickOnAddToCartWithOutAnyDetails()
                        .errorMessageIsDisplayed();
        Assert.assertTrue(errorMessageDisplayed);

    }



}