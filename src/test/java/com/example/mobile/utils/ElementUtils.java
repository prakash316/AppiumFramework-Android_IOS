package com.example.mobile.utils;

import com.example.mobile.support.Waits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/** Common element operations built on explicit waits. */
public final class ElementUtils {
    private final WebDriver driver;
    private final Waits waits;

    public ElementUtils(WebDriver driver) {
        this.driver = driver;
        this.waits = new Waits(driver);
    }

    public void tap(By locator) { waits.clickable(locator).click(); }
    public void type(By locator, CharSequence value) { waits.visible(locator).sendKeys(value); }
    public void replaceText(By locator, CharSequence value) {
        WebElement element = waits.visible(locator);
        element.clear();
        element.sendKeys(value);
    }
    public String text(By locator) { return waits.visible(locator).getText(); }
    public String attribute(By locator, String name) { return waits.visible(locator).getAttribute(name); }
    public boolean isDisplayed(By locator) {
        List<WebElement> elements = driver.findElements(locator);
        return !elements.isEmpty() && elements.get(0).isDisplayed();
    }
    public int count(By locator) { return driver.findElements(locator).size(); }
    public void tapIfPresent(By locator) {
        List<WebElement> elements = driver.findElements(locator);
        if (!elements.isEmpty() && elements.get(0).isDisplayed()) elements.get(0).click();
    }
}
