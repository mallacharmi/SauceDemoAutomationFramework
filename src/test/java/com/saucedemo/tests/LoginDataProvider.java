
package com.saucedemo.tests;

import org.testng.annotations.DataProvider;

public class LoginDataProvider {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {

        return new Object[][] {

                {"standard_user", "secret_sauce", "valid"},

                {"invalid_user", "secret_sauce", "invalid"},

                {"standard_user", "wrong_password", "invalid"},

                {"", "", "empty"},

                {"locked_out_user", "secret_sauce", "locked"}

        };
    }
}
