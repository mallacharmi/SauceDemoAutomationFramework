package com.saucedemo.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class ScreenshotTest extends BaseTest {

    @Test
    public void verifyScreenshotOnFailure() {

        driver.get("https://www.saucedemo.com/");

        Assert.assertEquals(
                driver.getTitle(),
                "Wrong Page Title",
                "Intentional failure to test screenshot capture"
        );
    }
}