
package com.saucedemo.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.pages.CartPage;

public class CartTest extends BaseTest {

    @Test
    public void verifyCartFunctionality() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.addFirstProductToCart();

        productsPage.openCart();

        CartPage cartPage = new CartPage(driver);

        Assert.assertEquals(
                cartPage.getCartItemCount(),
                1,
                "Cart should contain one product"
        );

        List<String> names = cartPage.getProductNames();

        List<String> prices = cartPage.getProductPrices();

        Assert.assertEquals(
                names.get(0),
                "Sauce Labs Backpack"
        );

        Assert.assertEquals(
                prices.get(0),
                "$29.99"
        );

        System.out.println("Cart Product: " + names.get(0));

        System.out.println("Cart Price: " + prices.get(0));

        cartPage.removeFirstProduct();

        Assert.assertEquals(
                cartPage.getCartItemCount(),
                0,
                "Cart should be empty after removing product"
        );

        System.out.println("Product removed successfully");

        System.out.println("Cart test passed");
    }
}
