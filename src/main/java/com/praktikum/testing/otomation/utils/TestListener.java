package com.praktikum.testing.otomation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.lang.reflect.Field;

public class TestListener implements ITestListener {

    // Memanggil Manager Report
    private static ExtentReports extent = ExtentReportManager.getInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    // --- TAMBAHAN PENTING: METHOD INI WAJIB ADA ---
    // Gunanya agar class Test (AuthenticationTest, dll) bisa menulis log langkah-langkah.
    public static ExtentTest getTest() {
        return test.get();
    }
    // ----------------------------------------------

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        if (test.get() != null) {
            test.get().log(Status.PASS, "Test Passed");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        if (test.get() != null) {
            test.get().log(Status.FAIL, "Test Failed: " + result.getThrowable());

            // LOGIKA REFLECTION (Mengambil driver dari BaseTest)
            WebDriver driver = null;
            try {
                Object currentClass = result.getInstance();
                Field driverField = currentClass.getClass().getSuperclass().getDeclaredField("driver");
                driverField.setAccessible(true);
                driver = (WebDriver) driverField.get(currentClass);
            } catch (Exception e) {
                // Diamkan saja
            }

            // AMBIL SCREENSHOT
            if (driver != null) {
                String path = ScreenshotUtil.captureScreenshot(driver, result.getMethod().getMethodName());
                if (path != null) {
                    test.get().addScreenCaptureFromPath(path);
                }
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        if (test.get() != null) {
            test.get().log(Status.SKIP, "Test Skipped");
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush();
        }
    }
}