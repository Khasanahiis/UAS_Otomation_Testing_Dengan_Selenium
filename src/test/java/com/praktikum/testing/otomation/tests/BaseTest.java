package com.praktikum.testing.otomation.tests;

import com.praktikum.testing.otomation.utils.TestListener; // Import TestListener
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.demoblaze.com");

        // Log info bahwa browser sudah terbuka (Hanya jika TestListener sudah aktif)
        if (TestListener.getTest() != null) {
            TestListener.getTest().info("Browser Chrome dibuka & Navigasi ke DemoBlaze");
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            if (TestListener.getTest() != null) {
                TestListener.getTest().info("Browser ditutup");
            }
        }
    }
}