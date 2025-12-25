package com.praktikum.testing.otomation.tests;

import com.praktikum.testing.otomation.pages.CartPage;
import com.praktikum.testing.otomation.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PurchaseFlowTest extends BaseTest {

    @Test
    public void testPlaceOrder() throws InterruptedException {
        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        // Pre-condition: Tambah barang dulu
        homePage.selectProduct("Samsung galaxy s6");
        cartPage.clickAddToCart();
        cartPage.handleAlert();

        // Masuk ke Cart
        homePage.clickCartMenu();

        // Checkout Flow
        cartPage.clickPlaceOrder();
        Thread.sleep(1000); // Tunggu modal
        cartPage.fillOrderForm("Iis", "Indonesia", "Cilacap", "12345", "12", "2025");
        cartPage.clickPurchase();

        Assert.assertTrue(cartPage.isPurchaseSuccess(), "Pembelian Gagal!");
        cartPage.clickOk();
    }
}