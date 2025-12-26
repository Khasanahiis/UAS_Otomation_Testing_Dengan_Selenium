package com.praktikum.testing.otomation.tests;

import com.praktikum.testing.otomation.pages.CartPage;
import com.praktikum.testing.otomation.pages.HomePage;
import com.praktikum.testing.otomation.utils.TestListener; // [PENTING] Import ini
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductCatalogTest extends BaseTest {

    @Test
    public void testAddProductToCart() {
        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        TestListener.getTest().info("1. Memilih produk 'Samsung galaxy s6'");
        homePage.selectProduct("Samsung galaxy s6");

        TestListener.getTest().info("2. Klik tombol 'Add to cart'");
        cartPage.clickAddToCart();

        TestListener.getTest().info("3. Muncul Alert (Pop-up)");
        String alertText = cartPage.handleAlert();

        TestListener.getTest().info("4. Validasi pesan alert adalah 'Product added'");
        Assert.assertEquals(alertText, "Product added");
    }

    @Test(description = "Reproduksi Bug: Bisa add to cart tanpa login")
    public void testAddCartWithoutLogin() {
        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        TestListener.getTest().info("1. (Guest User) Memilih produk 'Nokia lumia 1520'");
        homePage.selectProduct("Nokia lumia 1520");

        TestListener.getTest().info("2. Klik tombol 'Add to cart' tanpa login");
        cartPage.clickAddToCart();

        String alertText = cartPage.handleAlert();
        System.out.println("Alert Guest: " + alertText);
        TestListener.getTest().info("3. Alert muncul dengan pesan: " + alertText);

        // Jika bug masih ada, ini akan pass (Product added)
        TestListener.getTest().info("4. Validasi apakah sistem mengizinkan add to cart");
        Assert.assertEquals(alertText, "Product added");
    }
}