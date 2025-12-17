package com.lab.swag.pages;

import com.lab.swag.base.BasePage;
import com.lab.swag.utils.ConfigUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class HomePage extends BasePage {
    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[1]/div[1]/a/img")
    private WebElement homeLogo;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[3]/div/div/div[3]/div[2]/div/div[2]/div[3]/div[2]/input")
    private WebElement addGiftCard;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[1]/div[3]/form/input[1]")
    private WebElement searchField;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[1]/div[3]/form/input[2]")
    private WebElement searchButton;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[1]/div[2]/div[1]/ul/li[3]/a/span[1]")
    private WebElement shoppingCartButton;

    public boolean isHomeMessageDisplayed() {
        return homeLogo.isDisplayed();
    }

    public GiftCardPage clickOnAddCardToCard() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(addGiftCard));
        addGiftCard.click();
        return new GiftCardPage(driver);
    }

    public HomePage clickOnAddCardToCardForGift() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(addGiftCard));
        addGiftCard.click();
        return this;
    }

    public SearchingPage searchForAnItem(String item) {
        searchField.sendKeys(item);
        searchButton.click();
        return new SearchingPage(driver);
    }

    public HomePage load() {
        driver.get(ConfigUtils.getInstance().getBaseUrl());
        return this;
    }
}
