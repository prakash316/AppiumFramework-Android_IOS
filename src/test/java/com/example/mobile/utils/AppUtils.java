package com.example.mobile.utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.remote.SupportsRotation;
import org.openqa.selenium.ScreenOrientation;

public final class AppUtils {
    private final AppiumDriver driver;
    public AppUtils(AppiumDriver driver) { this.driver = driver; }

    private InteractsWithApps apps() { return (InteractsWithApps) driver; }
    private SupportsRotation rotationSupport() { return (SupportsRotation) driver; }

    public void background(int seconds) { apps().runAppInBackground(java.time.Duration.ofSeconds(seconds)); }
    public void activate(String appIdOrBundleId) { apps().activateApp(appIdOrBundleId); }
    public void terminate(String appIdOrBundleId) { apps().terminateApp(appIdOrBundleId); }
    /** Stops and relaunches the app. App data is preserved; Java client 9 removed resetApp(). */
    public void restart(String appIdOrBundleId) {
        apps().terminateApp(appIdOrBundleId);
        apps().activateApp(appIdOrBundleId);
    }
    public void rotate(ScreenOrientation orientation) { rotationSupport().rotate(orientation); }
    public ScreenOrientation orientation() { return rotationSupport().getOrientation(); }
}
