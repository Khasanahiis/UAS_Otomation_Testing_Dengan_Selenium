package com.praktikum.testing.otomation.tests;

import com.praktikum.testing.otomation.pages.CartPage;
import com.praktikum.testing.otomation.pages.HomePage;
import com.praktikum.testing.otomation.utils.TestListener; // [PENTING] Import ini
import org.testng.Assert;
import org.testng.annotations.Test;

public class PurchaseFlowTest extends BaseTest {

    @Test
    public void testPlaceOrder() throws InterruptedException {
        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        // Pre-condition
        TestListener.getTest().info("1. Pre-condition: Menambahkan 'Samsung galaxy s6' ke cart");
        homePage.selectProduct("Samsung galaxy s6");
        cartPage.clickAddToCart();
        cartPage.handleAlert();

        // Masuk ke Cart
        TestListener.getTest().info("2. Klik menu 'Cart'");
        homePage.clickCartMenu();

        // Checkout Flow
        TestListener.getTest().info("3. Klik tombol 'Place Order'");
        cartPage.clickPlaceOrder();

        Thread.sleep(1000); // Tunggu modal

        TestListener.getTest().info("4. Mengisi Form Order (Nama: Iis, Kota: Cilacap, dll)");
        cartPage.fillOrderForm("Iis", "Indonesia", "Cilacap", "12345", "12", "2025");

        TestListener.getTest().info("5. Klik tombol 'Purchase'");
        cartPage.clickPurchase();

        TestListener.getTest().info("6. Verifikasi pesan sukses pembelian");
        Assert.assertTrue(cartPage.isPurchaseSuccess(), "Pembelian Gagal!");

        cartPage.clickOk();
    }
}