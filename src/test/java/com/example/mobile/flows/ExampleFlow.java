package com.example.mobile.flows;

import com.example.mobile.screens.ExampleScreen;
import org.openqa.selenium.WebDriver;

public class ExampleFlow {
    private final ExampleScreen exampleScreen;

    public ExampleFlow(WebDriver driver) { this.exampleScreen = new ExampleScreen(driver); }
    public boolean completeExampleJourney() {
        if (!exampleScreen.isLoaded()) return false;
        exampleScreen.continueToNextScreen();
        return true;
    }
}
