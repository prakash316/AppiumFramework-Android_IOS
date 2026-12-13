package com.example.mobile.support;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedCondition;

import java.time.Duration;

public final class Waits {
    private final WebDriverWait wait;

    public Waits(WebDriver driver) {
        this(driver, Duration.ofSeconds(Long.parseLong(Config.get("timeouts.explicitWaitSeconds", "15"))));
    }

    public Waits(WebDriver driver, Duration timeout) {
        this.wait = new WebDriverWait(driver, timeout);
    }

    public WebElement visible(By locator) { return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)); }
    public WebElement clickable(By locator) { return wait.until(ExpectedConditions.elementToBeClickable(locator)); }
    public boolean gone(By locator) { return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator)); }
    public boolean textPresent(By locator, String text) { return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text)); }
    public WebElement present(By locator) { return wait.until(ExpectedConditions.presenceOfElementLocated(locator)); }
    public boolean enabled(By locator) { return wait.until(d -> d.findElement(locator).isEnabled()); }
    public boolean selected(By locator) { return wait.until(d -> d.findElement(locator).isSelected()); }
    public <T> T until(ExpectedCondition<T> condition) { return wait.until(condition); }
}
