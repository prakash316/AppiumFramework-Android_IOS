package com.example.mobile.support;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;

/** Builds a native Appium driver for Android/iOS, or a Selenium browser driver when platform=web. */
public final class DriverFactory {
    private DriverFactory() { }

    public static WebDriver createDriver() {
        String platform = Config.get("platform", "android").toLowerCase();
        URL server = serverUrl();
        WebDriver driver;
        switch (platform) {
            case "android" -> driver = new AndroidDriver(server, androidOptions());
            case "ios" -> driver = new IOSDriver(server, iosOptions());
            case "web" -> driver = new RemoteWebDriver(server, browserOptions());
            default -> throw new IllegalArgumentException("Unsupported platform '" + platform + "'. Use android, ios, or web.");
        }
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Long.parseLong(Config.get("timeouts.pageLoadSeconds", "60"))));
        return driver;
    }

    private static UiAutomator2Options androidOptions() {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(Config.get("android.deviceName", "Android Emulator"))
                .setAutomationName(Config.get("android.automationName", "UiAutomator2"));
        setIfPresent(options, "platformVersion", Config.get("android.platformVersion", ""));
        setIfPresent(options, "udid", Config.get("android.udid", ""));
        setIfPresent(options, "app", Config.get("app.path", ""));
        setIfPresent(options, "appPackage", Config.get("android.appPackage", ""));
        setIfPresent(options, "appActivity", Config.get("android.appActivity", ""));
        options.setNoReset(Config.getBoolean("appium.noReset", false));
        options.setNewCommandTimeout(Duration.ofSeconds(Long.parseLong(Config.get("appium.newCommandTimeoutSeconds", "120"))));
        return options;
    }

    private static XCUITestOptions iosOptions() {
        XCUITestOptions options = new XCUITestOptions()
                .setDeviceName(Config.get("ios.deviceName", "iPhone Simulator"))
                .setAutomationName(Config.get("ios.automationName", "XCUITest"));
        setIfPresent(options, "platformVersion", Config.get("ios.platformVersion", ""));
        setIfPresent(options, "udid", Config.get("ios.udid", ""));
        setIfPresent(options, "app", Config.get("app.path", ""));
        setIfPresent(options, "bundleId", Config.get("ios.bundleId", ""));
        options.setNoReset(Config.getBoolean("appium.noReset", false));
        options.setNewCommandTimeout(Duration.ofSeconds(Long.parseLong(Config.get("appium.newCommandTimeoutSeconds", "120"))));
        return options;
    }

    private static MutableCapabilities browserOptions() {
        String browser = Config.get("web.browser", "chrome").toLowerCase();
        if (browser.equals("chrome")) return new ChromeOptions();
        MutableCapabilities caps = new MutableCapabilities();
        caps.setCapability("browserName", browser);
        return caps;
    }

    private static void setIfPresent(MutableCapabilities options, String key, String value) {
        if (value != null && !value.isBlank()) options.setCapability(key, value);
    }

    private static URL serverUrl() {
        try {
            return URI.create(Config.get("appium.serverUrl", "http://127.0.0.1:4723")).toURL();
        } catch (MalformedURLException | IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid appium.serverUrl", e);
        }
    }
}
