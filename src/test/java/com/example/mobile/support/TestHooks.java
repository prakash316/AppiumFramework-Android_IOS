package com.example.mobile.support;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class TestHooks {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    @BeforeMethod(alwaysRun = true)
    public void setUpDriver() { DRIVER.set(DriverFactory.createDriver()); }

    protected WebDriver driver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) throw new IllegalStateException("Driver is not initialized. Is the test extending TestHooks?");
        return driver;
    }

    @AfterMethod(alwaysRun = true)
    public void quitDriver() {
        WebDriver driver = DRIVER.get();
        try { if (driver != null) driver.quit(); }
        finally { DRIVER.remove(); }
    }
}
