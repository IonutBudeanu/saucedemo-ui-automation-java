package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage {
    private final By title = By.cssSelector("span.title");
    private final By completeHeader = By.cssSelector("h2.complete-header");

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    public boolean isAt() {
        return waits.visible(title).getText().contains("Checkout: Complete!");
    }

    public String getConfirmationMessage() {
        return waits.visible(completeHeader).getText();
    }
}
