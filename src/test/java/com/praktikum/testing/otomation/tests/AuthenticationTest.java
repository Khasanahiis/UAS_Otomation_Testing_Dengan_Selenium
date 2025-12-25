package com.praktikum.testing.otomation.tests;

import com.praktikum.testing.otomation.pages.HomePage;
import com.praktikum.testing.otomation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthenticationTest extends BaseTest {

    @Test
    public void testLoginValid() throws InterruptedException {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        homePage.clickLoginMenu();
        Thread.sleep(1000); // Tunggu modal animasi
        loginPage.login("iis", "123"); // Ganti dengan user valid Anda

        Assert.assertTrue(homePage.isUserLoggedIn("iis"), "Gagal Login!");
    }
}