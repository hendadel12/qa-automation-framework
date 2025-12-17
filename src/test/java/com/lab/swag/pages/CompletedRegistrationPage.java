package com.lab.swag.pages;

import com.lab.swag.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CompletedRegistrationPage extends BasePage {
    public CompletedRegistrationPage(WebDriver driver) {
        super(driver);
    }
    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/div/div[1]/h1")
    private WebElement messageOfRegSuccess;
    public boolean displayedOfReg(){
       return messageOfRegSuccess.isDisplayed();

    }



}
