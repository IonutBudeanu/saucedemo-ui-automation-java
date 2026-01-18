package com.saucedemo.steps;

import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutCompletePage;
import com.saucedemo.pages.CheckoutStepOnePage;
import com.saucedemo.pages.CheckoutStepTwoPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.ConfigReader;
import com.saucedemo.utils.DriverFactory;
import org.openqa.selenium.WebDriver;

public class TestContext {
    private final WebDriver driver;
    private final String baseUrl;

    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private CheckoutStepOnePage checkoutStepOnePage;
    private CheckoutStepTwoPage checkoutStepTwoPage;
    private CheckoutCompletePage checkoutCompletePage;

    public TestContext() {
        this.driver = DriverFactory.getDriver();
        this.baseUrl = ConfigReader.get("baseUrl", "https://www.saucedemo.com/");
    }

    public WebDriver driver() { return driver; }
    public String baseUrl() { return baseUrl; }

    public LoginPage login() {
        if (loginPage == null) loginPage = new LoginPage(driver);
        return loginPage;
    }

    public InventoryPage inventory() {
        if (inventoryPage == null) inventoryPage = new InventoryPage(driver);
        return inventoryPage;
    }

    public CartPage cart() {
        if (cartPage == null) cartPage = new CartPage(driver);
        return cartPage;
    }

    public CheckoutStepOnePage checkout1() {
        if (checkoutStepOnePage == null) checkoutStepOnePage = new CheckoutStepOnePage(driver);
        return checkoutStepOnePage;
    }

    public CheckoutStepTwoPage checkout2() {
        if (checkoutStepTwoPage == null) checkoutStepTwoPage = new CheckoutStepTwoPage(driver);
        return checkoutStepTwoPage;
    }

    public CheckoutCompletePage complete() {
        if (checkoutCompletePage == null) checkoutCompletePage = new CheckoutCompletePage(driver);
        return checkoutCompletePage;
    }
}
