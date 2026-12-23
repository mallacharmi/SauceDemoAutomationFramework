
package com.saucedemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void verifyCompleteCheckout() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.addFirstProductToCart();

        productsPage.openCart();

        CartPage cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getCartItemCount(), 1);

        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        Assert.assertEquals(
                checkoutPage.getCheckoutTitle(),
                "Checkout: Your Information"
        );

        checkoutPage.enterCustomerDetails(
                "Charmi",
                "Malla",
                "533437"
        );

        checkoutPage.clickContinue();

        Assert.assertEquals(
                checkoutPage.getCheckoutTitle(),
                "Checkout: Overview"
        );

        Assert.assertEquals(
                checkoutPage.getSummaryProductName(),
                "Sauce Labs Backpack"
        );

        Assert.assertEquals(
                checkoutPage.getSummaryProductPrice(),
                "$29.99"
        );

        System.out.println("Order summary verified successfully");

        checkoutPage.clickFinish();

        Assert.assertEquals(
                checkoutPage.getCheckoutTitle(),
                "Checkout: Complete!"
        );

        Assert.assertEquals(
                checkoutPage.getConfirmationMessage(),
                "Thank you for your order!"
        );

        System.out.println("Order placed successfully");

        System.out.println("Checkout test passed");
    }
}
