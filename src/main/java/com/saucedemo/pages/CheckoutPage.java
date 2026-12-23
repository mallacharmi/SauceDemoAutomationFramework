
package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.saucedemo.utils.WaitUtils;

public class CheckoutPage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By postalCode = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By finishButton = By.id("finish");
    private By checkoutTitle = By.className("title");
    private By summaryProductName = By.className("inventory_item_name");
    private By summaryProductPrice = By.className("inventory_item_price");
    private By completeHeader = By.className("complete-header");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        waitUtils = new WaitUtils(driver);
    }

    public void enterFirstName(String name) {
        waitUtils.waitForVisibility(firstName).sendKeys(name);
    }

    public void enterLastName(String name) {
        waitUtils.waitForVisibility(lastName).sendKeys(name);
    }

    public void enterPostalCode(String code) {
        waitUtils.waitForVisibility(postalCode).sendKeys(code);
    }

    public void enterCustomerDetails(String first, String last, String postal) {
        enterFirstName(first);
        enterLastName(last);
        enterPostalCode(postal);
    }

    public void clickContinue() {
        waitUtils.waitForClickable(continueButton).click();
    }

    public String getCheckoutTitle() {
        return waitUtils.waitForVisibility(checkoutTitle).getText();
    }

    public String getSummaryProductName() {
        return waitUtils.waitForVisibility(summaryProductName).getText();
    }

    public String getSummaryProductPrice() {
        return waitUtils.waitForVisibility(summaryProductPrice).getText();
    }

    public void clickFinish() {
        waitUtils.waitForClickable(finishButton).click();
    }

    public String getConfirmationMessage() {
        return waitUtils.waitForVisibility(completeHeader).getText();
    }
}
