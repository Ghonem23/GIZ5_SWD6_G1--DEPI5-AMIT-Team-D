package com.hms.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new IllegalStateException("config.properties file not found!");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load configuration file!", e);
        }
    }

    private ConfigReader() {
    }

    public static String getBaseUrl() {
        return System.getProperty("base.url", properties.getProperty("base.url"));
    }

    public static String getBrowser() {
        return System.getProperty("browser", properties.getProperty("browser", "chrome"));
    }

    public static boolean isHeadless() {
        String prop = System.getProperty("headless", properties.getProperty("headless", "false"));
        return Boolean.parseBoolean(prop);
    }

    public static int getExplicitWait() {
        return Integer.parseInt(properties.getProperty("explicit.wait", "10"));
    }

    public static String getAdminUsername() {
        String env = System.getenv("HMS_USERNAME");
        return (env != null && !env.isBlank()) ? env : properties.getProperty("admin.username");
    }

    public static String getAdminPassword() {
        String env = System.getenv("HMS_PASSWORD");
        return (env != null && !env.isBlank()) ? env : properties.getProperty("admin.password");
    }
}
