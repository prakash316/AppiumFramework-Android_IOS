package com.example.mobile.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/** Loads small .properties test data files from src/test/resources/testdata. */
public final class TestDataUtils {
    private TestDataUtils() { }

    public static Properties load(String resourceName) {
        String resource = resourceName.startsWith("/") ? resourceName.substring(1) : "testdata/" + resourceName;
        Properties properties = new Properties();
        try (InputStream input = Thread.currentThread().getContextClassLoader().getResourceAsStream(resource)) {
            if (input == null) throw new IllegalArgumentException("Test data resource not found: " + resource);
            properties.load(input);
            return properties;
        } catch (IOException e) {
            throw new IllegalStateException("Could not load test data: " + resource, e);
        }
    }

    public static String value(Properties properties, String key) {
        String value = properties.getProperty(key);
        if (value == null) throw new IllegalArgumentException("Missing test data key: " + key);
        return value;
    }
}
