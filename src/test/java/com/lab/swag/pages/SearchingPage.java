package com.lab.swag.pages;

import com.lab.swag.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchingPage extends BasePage {
    public SearchingPage(WebDriver driver) {
        super(driver);
    }
    @FindBy (xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[3]/div[1]/div/div/div[2]/h2/a")
    private WebElement itemName;


    public String getName(){
        return itemName.getText();
    }
}
