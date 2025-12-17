package com.lab.swag.pages;

import com.lab.swag.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CompletedCheckOutPage extends BasePage {

    public CompletedCheckOutPage(WebDriver driver) {
        super(driver);
    }
    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[1]/h1")
    private WebElement thanksMessage;

    public boolean MessageDisplayed(){
        return thanksMessage.isDisplayed();

    }

}
