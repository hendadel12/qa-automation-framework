package com.lab.swag.pages;

import com.lab.swag.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import javax.xml.xpath.XPath;

public class GiftCardPage extends BasePage {

    public GiftCardPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[1]/div[2]/div[1]/ul/li[3]/a")
    private WebElement shippingPage;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[3]/div/div/div[3]/div[2]/div/div[2]/div[3]/div[2]/input")
    private WebElement  nameGiftCard;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/div[2]/div/form/div/div[1]/div[2]/div[6]/div/input[1]")
    private WebElement changeQty;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/div[2]/div/form/div/div[1]/div[2]/div[6]/div/input[2]")
    private WebElement addToCartButton;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/div[2]/div/form/div/div[1]/div[2]/div[4]/div[1]/input")
    private WebElement recipientsNameInput;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/div[2]/div/form/div/div[1]/div[2]/div[4]/div[2]/input")
    private WebElement recipientsEmailInput;

    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/div[2]/div/form/div/div[1]/div[2]/div[4]/div[4]/input")
    private WebElement nameInput;

@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/div[2]/div/form/div/div[1]/div[2]/div[4]/div[4]/input")
private WebElement emailInput;

@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/div[2]/div/form/div/div[1]/div[2]/div[4]/div[5]/textarea")
private WebElement messageInput;

@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/div[2]/div/form/div/div[1]/div[2]/div[6]/div/input[2]")
private WebElement addToCartSubmit;

    public boolean giftCardNameDisplayed(){

        return nameGiftCard.isDisplayed();
    }

    public GiftCardPage changeQtyOfGiftCard(String Qty) {
        changeQty.clear();   // امسح القيمة القديمة
        changeQty.sendKeys(Qty); // دخل القيمة الجديدة
        return this;
    }
    public String getQtyValue() {
        return changeQty.getAttribute("value");
    }

// هنا الميثود المظبوط
public GiftCardPage putDetails(String recipientsName,String recipientsEmail ,String name,String email){
    recipientsNameInput.clear();
    recipientsNameInput.sendKeys(recipientsName);
    recipientsEmailInput.sendKeys(recipientsEmail);
    nameInput.sendKeys(name);
    emailInput.sendKeys(email);
   return  this;
}
public NotificationBarPage displayOfSuccessMessageWhenPutDetails(){
        addToCartSubmit.click();
        return new NotificationBarPage(driver);}


public NotificationBarPage clickOnAddToCartWithOutAnyDetails(){
        addToCartSubmit.click();
        return new NotificationBarPage(driver);
}
public GiftCardPage clickOnAddToCartToRedirectShoppingCart(){
        addToCartSubmit.click();
        return this;
}

    public ShoppingCartPage ClickOnShoppingCart(){
        shippingPage.click();
        return new ShoppingCartPage(driver);
    }
}