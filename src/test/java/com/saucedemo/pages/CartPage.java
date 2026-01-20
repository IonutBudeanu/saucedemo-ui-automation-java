package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends BasePage {
    private final By title = By.cssSelector("span.title");
    private final By cartItems = By.cssSelector(".cart_item");
    private final By removeButtons = By.cssSelector("button[data-test^='remove']");
    private final By checkoutBtn = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAt() {
        return waits.visible(title).getText().contains("Your Cart");
    }

    public int getCartItemCount() {
        List<WebElement> items = driver.findElements(cartItems);
        return items.size();
    }

    public void removeAllItems() {
        while (true) {
            List<WebElement> remove = driver.findElements(removeButtons);
            if (remove.isEmpty()) break;
            remove.get(0).click();
        }
    }

    public boolean isEmpty() {
        return getCartItemCount() == 0;
    }

    public void startCheckout() {
        waits.clickable(checkoutBtn).click();
    }
}
