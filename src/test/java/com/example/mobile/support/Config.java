package com.example.mobile.support;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Loads defaults from resources/config/framework.properties; system properties and env vars override them. */
public final class Config {
    private static final Properties VALUES = new Properties();

    static {
        String file = System.getProperty("config.file");
        if (file == null || file.isBlank()) file = "src/test/resources/config/framework.properties";
        try (InputStream input = Files.newInputStream(Path.of(file))) {
            VALUES.load(input);
        } catch (IOException e) {
            throw new ExceptionInInitializerError("Cannot read config file " + file + ": " + e.getMessage());
        }
    }

    private Config() { }

    public static String get(String key) {
        String envKey = key.replaceAll("([a-z])([A-Z])", "$1_$2").replace('.', '_').toUpperCase();
        String value = System.getProperty(key);
        if (value == null || value.isBlank()) value = System.getenv(envKey);
        if (value == null || value.isBlank()) value = VALUES.getProperty(key);
        if (value == null || value.isBlank()) throw new IllegalArgumentException("Missing configuration: " + key);
        return value.trim();
    }

    public static String get(String key, String fallback) {
        String value = System.getProperty(key);
        if (value == null || value.isBlank()) value = System.getenv(key.replace('.', '_').toUpperCase());
        if (value == null || value.isBlank()) value = VALUES.getProperty(key, fallback);
        return value.trim();
    }

    public static boolean getBoolean(String key, boolean fallback) {
        return Boolean.parseBoolean(get(key, Boolean.toString(fallback)));
    }
}
