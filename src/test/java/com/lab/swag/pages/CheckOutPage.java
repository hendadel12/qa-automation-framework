package com.lab.swag.pages;

import com.lab.swag.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class CheckOutPage extends BasePage {
    public CheckOutPage(WebDriver driver) {
        super(driver);
    }
    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/ol/li[1]/div[2]/form/div/div/div/div/div/div/div[1]/input")
    private WebElement firstNameInput;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/ol/li[1]/div[2]/form/div/div/div/div/div/div/div[2]/input")
    private WebElement lastNameInput;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/ol/li[1]/div[2]/form/div/div/div/div/div/div/div[3]/input")
    private WebElement emailInput;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/ol/li[1]/div[2]/form/div/div/div/div/div/div/div[4]/input")
    private WebElement companyInput;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/ol/li[1]/div[2]/form/div/div/div/div/div/div/div[5]/select")
    private WebElement countryInput;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/ol/li[1]/div[2]/form/div/div/div/div/div/div/div[7]/input")
    private WebElement cityInput;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/ol/li[1]/div[2]/form/div/div/div/div/div/div/div[8]/input")
    private WebElement addressInput;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/ol/li[1]/div[2]/form/div/div/div/div/div/div/div[10]/input")
    private WebElement zipCodeInput;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/ol/li[1]/div[2]/form/div/div/div/div/div/div/div[11]/input")
    private WebElement phoneNoInput;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/ol/li[1]/div[2]/div/input")
    private WebElement continueButton;
@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/ol/li[2]/div[2]/form/div/div/div/ul/li[1]")
private WebElement cashMethods;

@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/ol/li[2]/div[2]/div/input")
private WebElement contButton;
@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/ol/li[3]/div[2]/div/input")
private WebElement contPayMethods;

@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/ol/li[4]/div[2]/div[2]/input")
private WebElement confirmButton;

@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/div/div[1]")
private WebElement successOrder;

@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/ol/li[1]/div[2]/div/input")
private WebElement continueSubmit1;

@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/ol/li[2]/div[2]/div/input")
private WebElement continueSubmit2;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/ol/li[3]/div[2]/div/input")
    private WebElement continueSubmit3;

    @FindBy(xpath = "@FindBy(xpath = \"/html/body/div[4]/div[1]/div[4]/div/div/div[2]/ol/li[3]/div[2]/div/input\")\n" +
            "    private WebElement continueSubmit3;")
    private WebElement continueSubmit4;

    public CheckOutPage enterInputToCheckOut(String fName,String lName,String email,String company,String countryName,String cityName,String addressName,String zipCode,String phoneNo){
        firstNameInput.clear();
        firstNameInput.sendKeys(fName);
        lastNameInput.clear();
        lastNameInput.sendKeys(lName);
        emailInput.clear();
        emailInput.sendKeys(email);
        companyInput.clear();
        companyInput.sendKeys(company);
        Select countryDropdown = new Select(countryInput);
        countryDropdown.selectByVisibleText(countryName);
        cityInput.clear();
        cityInput.sendKeys(cityName);
        addressInput.clear();
        addressInput.sendKeys(addressName);
        zipCodeInput.clear();
        zipCodeInput.sendKeys(zipCode);
        phoneNoInput.clear();
        phoneNoInput.sendKeys(phoneNo);
        continueButton.click();
        cashMethods.click();
        contButton.click();
        contPayMethods.click();
        confirmButton.click();
return this;

    }
    public CheckOutPage clickOnContinueSubmit1(){
        continueSubmit1.click();
        return this;
    }
    public CheckOutPage clickOnContinueSubmit2(){
        continueSubmit2.click();
        return this;
    }
    public CheckOutPage clickOnContinueSubmit3(){
        continueSubmit3.click();
        return this;
    }
    public CompletedCheckOutPage clickOnContinueSubmit4(){
        continueSubmit4.click();
        return new CompletedCheckOutPage(driver);
    }



    public String getTextOfSuccessMessage(){
        return successOrder.getText();
}

}
