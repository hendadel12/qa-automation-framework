package com.lab.swag.pages;

import com.lab.swag.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {
    public RegistrationPage(WebDriver driver) {
        super(driver);
    }
@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/form/div/div[2]/div[2]/div[2]/div[1]/div[2]/input")
    private WebElement genderButton;
    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/form/div/div[2]/div[2]/div[2]/div[2]/input")
    private WebElement firstNameInput;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/form/div/div[2]/div[2]/div[2]/div[3]/input")
    private WebElement lastNameInput;


    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/form/div/div[2]/div[2]/div[2]/div[4]/input")
    private WebElement email1Input;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/form/div/div[2]/div[3]/div[2]/div[1]/input")
    private WebElement password1Input;


    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/form/div/div[2]/div[3]/div[2]/div[2]/input")
    private WebElement confPassword1Input;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/form/div/div[2]/div[4]/input")
    private WebElement registerButton;




    public RegistrationPage clickOnGenderButton(){
        genderButton.click();
        return this;
    }
    public CompletedRegistrationPage registrationInput(String fName,String lName,String email1,String password1,String conPassword1){
        firstNameInput.sendKeys(fName);
        lastNameInput.sendKeys(lName);
        email1Input.sendKeys(email1);
        password1Input.sendKeys(password1);
        confPassword1Input.sendKeys(conPassword1);
        registerButton.click();
return new CompletedRegistrationPage(driver);
    }


}
