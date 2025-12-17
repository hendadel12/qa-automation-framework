package com.lab.swag.pages;

import com.lab.swag.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ShoppingCartPage extends BasePage {

    public ShoppingCartPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/div/form/div[2]/div[2]/div[4]/button")
    private WebElement checkOutButton;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/div/form/div[2]/div[2]/div[2]/input")
    private WebElement checkbox;

    public CheckOutPage ClickOnCheckOutButton(){
        checkOutButton.click();
        return new CheckOutPage(driver);


    }
public ShoppingCartPage clickOnCheckBox(){
        checkbox.click();
        return this;
}

}
