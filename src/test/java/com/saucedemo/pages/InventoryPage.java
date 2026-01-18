package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage extends BasePage {
    private final By title = By.cssSelector("span.title");
    private final By items = By.cssSelector(".inventory_item");
    private final By itemName = By.cssSelector(".inventory_item_name");
    private final By itemPrice = By.cssSelector(".inventory_item_price");
    private final By addToCartButtons = By.cssSelector("button.btn_inventory");
    private final By cartLink = By.cssSelector("a.shopping_cart_link");
    private final By cartBadge = By.cssSelector("span.shopping_cart_badge");

    // Menu
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By menuPanel = By.cssSelector(".bm-menu-wrap");
    private final By menuClose = By.id("react-burger-cross-btn");
    private final By menuAllItems = By.id("inventory_sidebar_link");
    private final By menuAbout = By.id("about_sidebar_link");
    private final By menuLogout = By.id("logout_sidebar_link");
    private final By menuReset = By.id("reset_sidebar_link");

    private final By sortSelect = By.cssSelector("[data-test='product-sort-container']");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAt() {
        return waits.visible(title).getText().contains("Products");
    }

    public void openCart() {
        waits.clickable(cartLink).click();
    }

    public int getCartCount() {
        List<WebElement> badges = driver.findElements(cartBadge);
        if (badges.isEmpty()) return 0;
        String txt = badges.get(0).getText().trim();
        if (txt.isBlank()) return 0;
        return Integer.parseInt(txt);
    }

    public int getInventoryCount() {
        return driver.findElements(items).size();
    }

    public void addAllItemsToCart() {
        waits.visible(items);
        List<WebElement> buttons = driver.findElements(addToCartButtons);
        for (WebElement btn : buttons) {
            String label = btn.getText().trim().toLowerCase();
            if (label.contains("add to cart")) {
                btn.click();
            }
        }
    }

    public void removeAllItemsFromInventory() {
        waits.visible(items);
        List<WebElement> buttons = driver.findElements(addToCartButtons);
        for (WebElement btn : buttons) {
            String label = btn.getText().trim().toLowerCase();
            if (label.contains("remove")) {
                btn.click();
            }
        }
    }

    public void openMenu() {
        waits.clickable(menuButton).click();
        waits.visible(menuPanel);
    }

    public void closeMenu() {
        waits.clickable(menuClose).click();
        waits.invisible(menuPanel);
    }

    public boolean menuItemExists(String item) {
        openMenu();
        boolean present = switch (item.toLowerCase()) {
            case "all items" -> !driver.findElements(menuAllItems).isEmpty();
            case "about" -> !driver.findElements(menuAbout).isEmpty();
            case "logout" -> !driver.findElements(menuLogout).isEmpty();
            case "reset app state" -> !driver.findElements(menuReset).isEmpty();
            default -> false;
        };
        closeMenu();
        return present;
    }

    public void clickMenuItem(String item) {
        openMenu();
        switch (item.toLowerCase()) {
            case "all items" -> waits.clickable(menuAllItems).click();
            case "about" -> waits.clickable(menuAbout).click();
            case "logout" -> waits.clickable(menuLogout).click();
            case "reset app state" -> waits.clickable(menuReset).click();
            default -> throw new IllegalArgumentException("Unknown menu item: " + item);
        }
    }

    public List<String> getVisibleItemNames() {
        waits.visible(items);
        return driver.findElements(itemName).stream().map(e -> e.getText().trim()).collect(Collectors.toList());
    }

    public List<Double> getVisibleItemPrices() {
        waits.visible(items);
        return driver.findElements(itemPrice).stream()
                .map(e -> e.getText().replace("$", "").trim())
                .map(Double::parseDouble)
                .collect(Collectors.toList());
    }

    public void selectSortOption(String visibleText) {
        WebElement selectEl = waits.visible(sortSelect);
        new Select(selectEl).selectByVisibleText(visibleText);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        wait.until(ExpectedConditions.textToBe(By.cssSelector("[data-test='active-option']"), visibleText));
    }

    public boolean isSortedByNameAsc() {
        List<String> names = getVisibleItemNames();
        List<String> sorted = new ArrayList<>(names);
        sorted.sort(String.CASE_INSENSITIVE_ORDER);
        return names.equals(sorted);
    }

    public boolean isSortedByNameDesc() {
        List<String> names = getVisibleItemNames();
        List<String> sorted = new ArrayList<>(names);
        sorted.sort(String.CASE_INSENSITIVE_ORDER.reversed());
        return names.equals(sorted);
    }

    public boolean isSortedByPriceAsc() {
        List<Double> prices = getVisibleItemPrices();
        List<Double> sorted = new ArrayList<>(prices);
        sorted.sort(Comparator.naturalOrder());
        return prices.equals(sorted);
    }

    public boolean isSortedByPriceDesc() {
        List<Double> prices = getVisibleItemPrices();
        List<Double> sorted = new ArrayList<>(prices);
        sorted.sort(Comparator.reverseOrder());
        return prices.equals(sorted);
    }
}
