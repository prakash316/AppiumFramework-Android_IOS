package com.example.mobile.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotUtils {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS");
    private ScreenshotUtils() { }

    public static Path capture(WebDriver driver, String name) throws IOException {
        if (!(driver instanceof TakesScreenshot screenshotDriver))
            throw new IllegalArgumentException("This driver does not support screenshots");
        Path directory = Path.of("screenshots");
        Files.createDirectories(directory);
        String safeName = name.replaceAll("[^a-zA-Z0-9._-]", "_");
        Path destination = directory.resolve(safeName + "-" + LocalDateTime.now().format(FORMAT) + ".png");
        Files.copy(screenshotDriver.getScreenshotAs(OutputType.FILE).toPath(), destination);
        return destination;
    }
}
