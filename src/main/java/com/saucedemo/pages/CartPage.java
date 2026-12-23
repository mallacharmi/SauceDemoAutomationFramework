
package com.saucedemo.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.saucedemo.utils.WaitUtils;

public class CartPage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    private By cartItems = By.className("cart_item");
    private By productNames = By.className("inventory_item_name");
    private By productPrices = By.className("inventory_item_price");
    private By checkoutButton = By.id("checkout");
    private By continueShoppingButton = By.id("continue-shopping");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        waitUtils = new WaitUtils(driver);
    }

    public List<String> getProductNames() {

        List<WebElement> elements = driver.findElements(productNames);

        List<String> names = new ArrayList<>();

        for (WebElement element : elements) {
            names.add(element.getText());
        }

        return names;
    }

    public List<String> getProductPrices() {

        List<WebElement> elements = driver.findElements(productPrices);

        List<String> prices = new ArrayList<>();

        for (WebElement element : elements) {
            prices.add(element.getText());
        }

        return prices;
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public void removeFirstProduct() {

        WebElement firstItem = waitUtils.waitForVisibility(cartItems);

        firstItem.findElement(By.tagName("button")).click();
    }

    public void clickCheckout() {
        waitUtils.waitForClickable(checkoutButton).click();
    }

    public void clickContinueShopping() {
        waitUtils.waitForClickable(continueShoppingButton).click();
    }
}
