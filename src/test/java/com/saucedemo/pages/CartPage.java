package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends BasePage {
    private final By title = By.cssSelector("span.title");
    private final By cartItems = By.cssSelector(".cart_item");
    private final By removeButtons = By.cssSelector("button.cart_button");
    private final By checkoutBtn = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAt() {
        return waits.visible(title).getText().contains("Your Cart");
    }

    public int getCartItemCount() {
        waits.visible(cartItems);
        return driver.findElements(cartItems).size();
    }

    public void removeAllItems() {
        List<WebElement> removes = driver.findElements(removeButtons);
        for (WebElement btn : removes) {
            btn.click();
        }
    }

    public void startCheckout() {
        waits.clickable(checkoutBtn).click();
    }
}
