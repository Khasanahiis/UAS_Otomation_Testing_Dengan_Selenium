package com.praktikum.testing.otomation.tests;

import com.praktikum.testing.otomation.pages.HomePage;
import com.praktikum.testing.otomation.pages.LoginPage;
import com.praktikum.testing.otomation.utils.TestListener; // [PENTING] Import ini
import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthenticationTest extends BaseTest {

    @Test
    public void testLoginValid() throws InterruptedException {
        // Log langkah awal
        TestListener.getTest().info("1. Membuka halaman utama DemoBlaze");

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        TestListener.getTest().info("2. Klik menu 'Log in' di navbar");
        homePage.clickLoginMenu();

        Thread.sleep(1000); // Tunggu modal animasi

        TestListener.getTest().info("3. Input username 'iis' dan password '123'");
        loginPage.login("iis", "123");

        TestListener.getTest().info("4. Verifikasi nama user 'Welcome iis' muncul");
        Assert.assertTrue(homePage.isUserLoggedIn("iis"), "Gagal Login!");
    }
}