package com.example.mobile.utils;

import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class AlertUtils {
    private final WebDriver driver;
    public AlertUtils(WebDriver driver) { this.driver = driver; }

    public Alert waitForAlert(Duration timeout) {
        return new WebDriverWait(driver, timeout).until(ExpectedConditions.alertIsPresent());
    }
    public boolean isPresent() {
        try { driver.switchTo().alert(); return true; }
        catch (NoAlertPresentException e) { return false; }
    }
    public String text(Duration timeout) { return waitForAlert(timeout).getText(); }
    public void accept(Duration timeout) { waitForAlert(timeout).accept(); }
    public void dismiss(Duration timeout) { waitForAlert(timeout).dismiss(); }
}
