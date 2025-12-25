package com.praktikum.testing.otomation.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {

    // Elements di Product Detail
    @FindBy(xpath = "//a[text()='Add to cart']")
    private WebElement addToCartBtn;

    // Elements di Cart Page
    @FindBy(xpath = "//button[text()='Place Order']")
    private WebElement placeOrderBtn;

    // Elements di Form Purchase
    @FindBy(id = "name") private WebElement nameInput;
    @FindBy(id = "country") private WebElement countryInput;
    @FindBy(id = "city") private WebElement cityInput;
    @FindBy(id = "card") private WebElement cardInput;
    @FindBy(id = "month") private WebElement monthInput;
    @FindBy(id = "year") private WebElement yearInput;
    @FindBy(xpath = "//button[text()='Purchase']") private WebElement purchaseBtn;

    @FindBy(xpath = "//h2[text()='Thank you for your purchase!']")
    private WebElement successMsg;

    @FindBy(xpath = "//button[text()='OK']")
    private WebElement okBtn;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void clickAddToCart() {
        click(addToCartBtn);
    }

    public String handleAlert() {
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        String text = alert.getText();
        alert.accept();
        return text;
    }

    public void clickPlaceOrder() {
        click(placeOrderBtn);
    }

    public void fillOrderForm(String name, String country, String city, String card, String month, String year) {
        type(nameInput, name);
        type(countryInput, country);
        type(cityInput, city);
        type(cardInput, card);
        type(monthInput, month);
        type(yearInput, year);
    }

    public void clickPurchase() {
        click(purchaseBtn);
    }

    public boolean isPurchaseSuccess() {
        return successMsg.isDisplayed();
    }

    public void clickOk() {
        click(okBtn);
    }
}