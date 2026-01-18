package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutStepOnePage extends BasePage {
    private final By title = By.cssSelector("span.title");
    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postalCode = By.id("postal-code");
    private final By continueBtn = By.id("continue");
    private final By error = By.cssSelector("h3[data-test='error']");

    public CheckoutStepOnePage(WebDriver driver) {
        super(driver);
    }

    public boolean isAt() {
        return waits.visible(title).getText().contains("Checkout: Your Information");
    }

    public void fill(String fn, String ln, String zip) {
        waits.visible(firstName).clear();
        waits.visible(firstName).sendKeys(fn);
        waits.visible(lastName).clear();
        waits.visible(lastName).sendKeys(ln);
        waits.visible(postalCode).clear();
        waits.visible(postalCode).sendKeys(zip);
    }

    public void continueCheckout() {
        waits.clickable(continueBtn).click();
    }

    public String getError() {
        return waits.visible(error).getText();
    }
}
