package com.saucedemo.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {
    private static final String CONFIG_PATH = "/config/config.properties";
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream is = ConfigReader.class.getResourceAsStream(CONFIG_PATH)) {
            if (is != null) {
                PROPS.load(is);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    private ConfigReader() {}

    public static String get(String key, String defaultValue) {
        String sys = System.getProperty(key);
        if (sys != null && !sys.isBlank()) return sys;
        String val = PROPS.getProperty(key);
        if (val != null && !val.isBlank()) return val;
        return defaultValue;
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String v = get(key, String.valueOf(defaultValue));
        return Boolean.parseBoolean(v);
    }
}
