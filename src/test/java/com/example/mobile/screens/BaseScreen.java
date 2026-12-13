package com.example.mobile.screens;

import com.example.mobile.support.Waits;
import com.example.mobile.utils.ElementUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public abstract class BaseScreen {
    protected final WebDriver driver;
    protected final Waits waits;
    protected final ElementUtils elements;

    protected BaseScreen(WebDriver driver) {
        this.driver = driver;
        this.waits = new Waits(driver);
        this.elements = new ElementUtils(driver);
    }

    protected void tap(By locator) { waits.clickable(locator).click(); }
    protected void enterText(By locator, String value) {
        WebElement element = waits.visible(locator);
        element.clear();
        element.sendKeys(value);
    }
    protected String text(By locator) { return waits.visible(locator).getText(); }
    protected boolean isVisible(By locator) {
        try { return waits.visible(locator).isDisplayed(); }
        catch (org.openqa.selenium.TimeoutException e) { return false; }
    }
}
