package com.example.mobile.screens;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.appium.java_client.AppiumBy;

/** Replace the sample locators with accessibility IDs from your application. */
public class ExampleScreen extends BaseScreen {
    private final By heading = AppiumBy.accessibilityId("welcome_heading");
    private final By continueButton = AppiumBy.accessibilityId("continue_button");

    public ExampleScreen(WebDriver driver) { super(driver); }
    public boolean isLoaded() { return isVisible(heading); }
    public void continueToNextScreen() { tap(continueButton); }
}
