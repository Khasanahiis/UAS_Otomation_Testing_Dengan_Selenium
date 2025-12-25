package com.praktikum.testing.otomation.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    // Method ini bertugas mengambil gambar dan menyimpannya ke folder test-output
    public static String captureScreenshot(WebDriver driver, String screenshotName) {
        try {
            // 1. Ambil Screenshot sebagai File
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);

            // 2. Buat nama file unik dengan tanggal & jam
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = screenshotName + "_" + timestamp + ".png";

            // 3. Tentukan lokasi simpan (Folder test-output/screenshots)
            String directory = System.getProperty("user.dir") + "/test-output/screenshots/";
            File finalDestination = new File(directory + fileName);

            // 4. Salin file dari memory ke folder fisik
            FileUtils.copyFile(source, finalDestination);

            // 5. Kembalikan PATH RELATIF (Penting agar gambar muncul di HTML Report)
            // Report HTML ada di folder 'test-output', jadi path gambarnya cukup 'screenshots/namafile.png'
            return "screenshots/" + fileName;

        } catch (IOException e) {
            System.out.println("Gagal mengambil screenshot: " + e.getMessage());
            return null;
        }
    }
}