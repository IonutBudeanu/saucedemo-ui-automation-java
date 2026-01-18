package com.saucedemo.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.Map;

public final class DriverFactory {
    private static final ThreadLocal<WebDriver> TL_DRIVER = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return TL_DRIVER.get();
    }

    public static void createAndSetDriver() {
        String browser = ConfigReader.get("browser", "chrome").toLowerCase();
        boolean headless = ConfigReader.getBoolean("headless", false);

        int width = Integer.parseInt(ConfigReader.get("window.width", "1366"));
        int height = Integer.parseInt(ConfigReader.get("window.height", "768"));

        WebDriver driver;

        switch (browser) {
            case "firefox" -> {
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions options = getFirefoxOptions(headless, width, height);
                driver = new FirefoxDriver(options);
            }

            case "edge" -> {
                WebDriverManager.edgedriver().setup();
                EdgeOptions options = getEdgeOptions(headless, width, height);
                driver = new EdgeDriver(options);
            }

            case "chrome" -> {
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = getChromeOptions(headless, width, height);
                driver = new ChromeDriver(options);
            }
            default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        if (!headless) {
            driver.manage().window().setSize(new org.openqa.selenium.Dimension(width, height));
            driver.manage().window().setPosition(new org.openqa.selenium.Point(50, 50)); // optional: not top-left
        }

        TL_DRIVER.set(driver);
    }

    private static @NonNull FirefoxOptions getFirefoxOptions(boolean headless, int width, int height) {
        FirefoxOptions options = new FirefoxOptions();
        if (headless) {
            options.addArguments("-headless");
            options.addArguments("--width=" + width);
            options.addArguments("--height=" + height);
        }

        options.addPreference("dom.webnotifications.enabled", false);
        options.addPreference("dom.push.enabled", false);

        options.addPreference("geo.enabled", false);
        options.addPreference("geo.provider.use_corelocation", false);
        options.addPreference("geo.prompt.testing", true);
        options.addPreference("geo.prompt.testing.allow", false);

        // Optional: disable password manager prompts
        options.addPreference("signon.rememberSignons", false);
        return options;
    }

    private static @NonNull EdgeOptions getEdgeOptions(boolean headless, int width, int height) {
        EdgeOptions options = new EdgeOptions();

        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=" + width + "," + height);
        } else {
            options.addArguments("--window-size=" + width + "," + height);
        }

        Map<String, Object> prefs = getEdgeStringMao();
        options.setExperimentalOption("prefs", prefs);

        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        return options;
    }

    private static @NonNull Map<String, Object> getEdgeStringMao() {
        Map<String, Object> prefs = new java.util.HashMap<>();
        prefs.put("profile.default_content_setting_values.notifications", 2); // block
        prefs.put("profile.default_content_setting_values.geolocation", 2);   // block
        prefs.put("profile.default_content_setting_values.media_stream_mic", 2);
        prefs.put("profile.default_content_setting_values.media_stream_camera", 2);
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        return prefs;
    }

    private static @NonNull ChromeOptions getChromeOptions(boolean headless, int width, int height) {
        ChromeOptions options = new ChromeOptions();

        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=" + width + "," + height);
        } else {

            options.addArguments("--window-size=" + width + "," + height);
        }

        Map<String, Object> prefs = getChromeStringMap();

        options.setExperimentalOption("prefs", prefs);

        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        return options;
    }

    private static @NonNull Map<String, Object> getChromeStringMap() {
        Map<String, Object> prefs = new java.util.HashMap<>();
        prefs.put("profile.default_content_setting_values.notifications", 2);
        prefs.put("profile.default_content_setting_values.geolocation", 2);
        prefs.put("profile.default_content_setting_values.media_stream_mic", 2);
        prefs.put("profile.default_content_setting_values.media_stream_camera", 2);

        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        return prefs;
    }


    public static void quitDriver() {
        WebDriver driver = TL_DRIVER.get();
        try {
            if (driver != null) driver.quit();
        } finally {
            TL_DRIVER.remove();
        }
    }
}
