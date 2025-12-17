package com.lab.swag.pages;

import com.lab.swag.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class NotificationBarPage extends BasePage {

    public NotificationBarPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "/html/body/div[3]/p[1]")
    private WebElement errorMessage;

    @FindBy(xpath = "/html/body/div[3]/p")
    private WebElement successMessage;

    public boolean successMessageIsDisplayed(){
        return successMessage.isDisplayed();
    }
    public boolean errorMessageIsDisplayed(){
        return errorMessage.isDisplayed();
    }

}
