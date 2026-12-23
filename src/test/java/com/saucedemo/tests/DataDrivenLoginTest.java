
package com.saucedemo.tests;

import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DataDrivenLoginTest extends BaseTest {

    @Test(dataProvider = "loginData",
            dataProviderClass = LoginDataProvider.class)

    public void verifyLogin(String username,
                            String password,
                            String expectedResult) {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(username, password);

        if (expectedResult.equals("valid")) {

            Assert.assertTrue(
                    driver.getCurrentUrl().contains("inventory.html"),
                    "Valid login failed"
            );

            System.out.println("Valid login passed");

        } else {

            String actualMessage = loginPage.getErrorMessage();

            if (expectedResult.equals("invalid")) {

                Assert.assertTrue(
                        actualMessage.contains("Username and password do not match"),
                        "Invalid login validation failed"
                );

            } else if (expectedResult.equals("empty")) {

                Assert.assertTrue(
                        actualMessage.contains("Username is required"),
                        "Empty login validation failed"
                );

            } else if (expectedResult.equals("locked")) {

                Assert.assertTrue(
                        actualMessage.contains("locked out"),
                        "Locked user validation failed"
                );
            }

            System.out.println(expectedResult + " login test passed");
        }
    }
}
