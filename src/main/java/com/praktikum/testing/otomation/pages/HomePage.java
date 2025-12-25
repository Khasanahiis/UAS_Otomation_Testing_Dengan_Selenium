package com.praktikum.testing.otomation.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(id = "login2")
    private WebElement loginMenu;

    @FindBy(id = "cartur")
    private WebElement cartMenu;

    @FindBy(id = "nameofuser")
    private WebElement nameOfUser;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void clickLoginMenu() {
        click(loginMenu);
    }

    public void clickCartMenu() {
        click(cartMenu);
    }

    public void selectProduct(String productName) {
        WebElement productLink = driver.findElement(By.linkText(productName));
        click(productLink);
    }

    public boolean isUserLoggedIn(String username) {
        return getText(nameOfUser).contains("Welcome " + username);
    }
}
