package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginBtn = By.id("login-button");
    private final By error = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open(String baseUrl) {
        driver.get(baseUrl);
        waits.visible(loginBtn);
    }

    public void login(String user, String pass) {
        waits.visible(username).clear();
        waits.visible(username).sendKeys(user);
        waits.visible(password).clear();
        waits.visible(password).sendKeys(pass);
        waits.clickable(loginBtn).click();
    }

    public String getError() {
        return waits.visible(error).getText();
    }
}
