package com.lab.swag.pages;

import com.lab.swag.base.BasePage;
import com.lab.swag.utils.ConfigUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    // ====== Elements ======
    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[2]/input")   // id بتاع الايميل/اليوزر
    private WebElement emailInput;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[3]/input")    // id بتاع الباسورد
    private WebElement passwordInput;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[5]/input") // زرار اللوجين
    private WebElement loginButton;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[1]/div[2]/div[1]/ul/li[1]/a")
    private WebElement registerPage;

    // ====== Constructor ======
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // ====== Actions ======
// فتح صفحة اللوجين
    public LoginPage load() {
        driver.get(ConfigUtils.getInstance().getBaseUrl()); // ✅ بدون /v1/
        return this;
    }
    // ميثود مختصره تعمل Login كله
    public HomePage login(String username, String password) {
        emailInput.sendKeys(username);
        passwordInput.sendKeys(password);
        loginButton.click();
        return new HomePage(driver);
    }

    public RegistrationPage clickOnRegisterPage(){
        registerPage.click();
        return new RegistrationPage(driver);
    }
}
