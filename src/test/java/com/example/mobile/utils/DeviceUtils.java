package com.example.mobile.utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.remote.SupportsRotation;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.ScreenOrientation;

/** Runtime device and platform information for cross-platform tests. */
public final class DeviceUtils {
    private final AppiumDriver driver;
    public DeviceUtils(AppiumDriver driver) { this.driver = driver; }

    public String platformName() { return String.valueOf(driver.getCapabilities().getCapability("platformName")); }
    public boolean isAndroid() { return "android".equalsIgnoreCase(platformName()); }
    public boolean isIOS() { return "ios".equalsIgnoreCase(platformName()); }
    public String deviceName() { return String.valueOf(driver.getCapabilities().getCapability("deviceName")); }
    public Dimension screenSize() { return driver.manage().window().getSize(); }
    public ScreenOrientation orientation() { return ((SupportsRotation) driver).getOrientation(); }
}
