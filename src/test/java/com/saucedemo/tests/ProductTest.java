
package com.saucedemo.tests;

import java.util.List;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;

public class ProductTest extends BaseTest {

    @Test
    public void verifyProductsAndCart() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);

        Assert.assertEquals(productsPage.getPageTitle(), "Products");

        List<String> names = productsPage.getProductNames();
        List<String> prices = productsPage.getProductPrices();

        Assert.assertEquals(names.size(), 6);
        Assert.assertEquals(prices.size(), 6);

        System.out.println("Product Names: " + names);
        System.out.println("Product Prices: " + prices);

        productsPage.addFirstProductToCart();

        String cartCount = productsPage.getCartCount();

        Assert.assertEquals(cartCount, "1");

        System.out.println("Product added to cart successfully");

        productsPage.removeFirstProductFromCart();

        productsPage.waitUntilCartBadgeDisappears();

        Assert.assertFalse(
                productsPage.isCartBadgeDisplayed(),
                "Cart badge should disappear after removing the product"
        );

        System.out.println("Product removed from cart successfully");
    }
}
