
package com.saucedemo.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.saucedemo.utils.WaitUtils;

public class ProductsPage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    private By pageTitle = By.className("title");
    private By productNames = By.className("inventory_item_name");
    private By productPrices = By.className("inventory_item_price");
    private By firstProduct = By.className("inventory_item");
    private By cartBadge = By.className("shopping_cart_badge");
    private By cartIcon = By.className("shopping_cart_link");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        waitUtils = new WaitUtils(driver);
    }

    public String getPageTitle() {
        return waitUtils.waitForVisibility(pageTitle).getText();
    }

    public List<String> getProductNames() {
        waitUtils.waitForVisibility(productNames);

        List<WebElement> elements = driver.findElements(productNames);
        List<String> names = new ArrayList<>();

        for (WebElement element : elements) {
            names.add(element.getText());
        }

        return names;
    }

    public List<String> getProductPrices() {
        waitUtils.waitForVisibility(productPrices);

        List<WebElement> elements = driver.findElements(productPrices);
        List<String> prices = new ArrayList<>();

        for (WebElement element : elements) {
            prices.add(element.getText());
        }

        return prices;
    }

    public void addFirstProductToCart() {
        WebElement product = waitUtils.waitForVisibility(firstProduct);

        WebElement addButton = product.findElement(
                By.cssSelector("button.btn_inventory")
        );

        System.out.println("Button before click: " + addButton.getText());

        waitUtils.waitForClickable(
                By.cssSelector(".inventory_item button.btn_inventory")
        ).click();

        System.out.println("Button after click: " +
                product.findElement(By.cssSelector("button.btn_inventory")).getText());
    }

    public String getCartCount() {
        return waitUtils.waitForVisibility(cartBadge).getText();
    }

    public void removeFirstProductFromCart() {
        WebElement product = waitUtils.waitForVisibility(firstProduct);
        product.findElement(By.tagName("button")).click();
    }

    public boolean isCartBadgeDisplayed() {
        return !driver.findElements(cartBadge).isEmpty();
    }

    public void waitUntilCartBadgeDisappears() {
        waitUtils.waitForInvisibility(cartBadge);
    }

    public void openCart() {
        waitUtils.waitForClickable(cartIcon).click();
    }
}
