
package com.saucedemo.tests;

import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void verifyValidLogin() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("standard_user", "secret_sauce");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "Login failed!"
        );

        System.out.println("Valid login test passed");
    }

    @Test
    public void verifyInvalidUsername() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("invalid_user", "secret_sauce");

        String actualMessage = loginPage.getErrorMessage();

        Assert.assertTrue(
                actualMessage.contains("Username and password do not match"),
                "Incorrect error message!"
        );

        System.out.println("Invalid username test passed");
    }

    @Test
    public void verifyInvalidPassword() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("standard_user", "wrong_password");

        String actualMessage = loginPage.getErrorMessage();

        Assert.assertTrue(
                actualMessage.contains("Username and password do not match"),
                "Incorrect error message!"
        );

        System.out.println("Invalid password test passed");
    }

    @Test
    public void verifyEmptyLogin() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("", "");

        String actualMessage = loginPage.getErrorMessage();

        Assert.assertTrue(
                actualMessage.contains("Username is required"),
                "Incorrect error message!"
        );

        System.out.println("Empty login test passed");
    }

    @Test
    public void verifyLockedOutUser() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("locked_out_user", "secret_sauce");

        String actualMessage = loginPage.getErrorMessage();

        Assert.assertTrue(
                actualMessage.contains("locked out"),
                "Incorrect error message!"
        );

        System.out.println("Locked user test passed");
    }
}
