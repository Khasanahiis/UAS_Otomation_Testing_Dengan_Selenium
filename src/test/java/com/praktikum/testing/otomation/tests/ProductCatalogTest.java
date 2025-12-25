package com.praktikum.testing.otomation.tests;

import com.praktikum.testing.otomation.pages.CartPage;
import com.praktikum.testing.otomation.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductCatalogTest extends BaseTest {

    @Test
    public void testAddProductToCart() {
        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.selectProduct("Samsung galaxy s6");
        cartPage.clickAddToCart();

        String alertText = cartPage.handleAlert();
        Assert.assertEquals(alertText, "Product added");
    }

    @Test(description = "Reproduksi Bug: Bisa add to cart tanpa login")
    public void testAddCartWithoutLogin() {
        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        // Langsung pilih produk tanpa login
        homePage.selectProduct("Nokia lumia 1520");
        cartPage.clickAddToCart();

        String alertText = cartPage.handleAlert();
        System.out.println("Alert Guest: " + alertText);

        // Jika bug masih ada, ini akan pass (Product added)
        // Jika bug fixed, ini harusnya fail atau expect "Please log in"
        Assert.assertEquals(alertText, "Product added");
    }
}