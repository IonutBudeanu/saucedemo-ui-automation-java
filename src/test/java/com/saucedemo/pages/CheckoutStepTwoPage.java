package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutStepTwoPage extends BasePage {
    private final By title = By.cssSelector("span.title");
    private final By finishBtn = By.id("finish");

    public CheckoutStepTwoPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAt() {
        return waits.visible(title).getText().contains("Checkout: Overview");
    }

    public void finish() {
        waits.clickable(finishBtn).click();
    }
}
