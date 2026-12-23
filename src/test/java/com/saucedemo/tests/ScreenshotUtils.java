
package com.saucedemo.utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtils {

    public static String captureScreenshot(WebDriver driver, String testName) {

        String timestamp =
                new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());

        String folderPath = "screenshots/";

        File folder = new File(folderPath);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        String filePath =
                folderPath + testName + "_" + timestamp + ".png";

        File source =
                ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        File destination = new File(filePath);

        try {

            FileHandler.copy(source, destination);

        } catch (IOException e) {

            throw new RuntimeException("Unable to save screenshot", e);
        }

        return filePath;
    }
}
