package com.example.mobile.utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.HidesKeyboard;

public final class KeyboardUtils {
    private final AppiumDriver driver;

    public KeyboardUtils(AppiumDriver driver) { this.driver = driver; }

    /** Hides the soft keyboard; safe to call when it is already hidden. */
    public void hide() {
        try { ((HidesKeyboard) driver).hideKeyboard(); }
        catch (org.openqa.selenium.WebDriverException ignored) { /* Keyboard may already be hidden. */ }
    }
}
