package com.example.mobile.utils;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.List;

/** W3C touch gestures that work with Android and iOS Appium sessions. */
public final class GestureUtils {
    public enum Direction { UP, DOWN, LEFT, RIGHT }

    private final AppiumDriver driver;
    private final PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

    public GestureUtils(AppiumDriver driver) { this.driver = driver; }

    public void tap(int x, int y) {
        Point point = new Point(x, y);
        Sequence sequence = new Sequence(finger, 0)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), point))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(sequence));
    }

    public void longPress(int x, int y, Duration hold) {
        Sequence sequence = new Sequence(finger, 0)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), new Point(x, y)))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(new org.openqa.selenium.interactions.Pause(finger, hold))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(sequence));
    }

    public void swipe(Direction direction) { swipe(direction, 0.75, 0.25); }

    /** Fractions are relative to the screen; defaults use a long but edge-safe swipe. */
    public void swipe(Direction direction, double distanceFraction, double edgeMarginFraction) {
        Dimension size = driver.manage().window().getSize();
        int marginX = (int) (size.width * edgeMarginFraction);
        int marginY = (int) (size.height * edgeMarginFraction);
        int centerX = size.width / 2;
        int centerY = size.height / 2;
        int x1 = centerX, y1 = centerY, x2 = centerX, y2 = centerY;
        int dx = (int) (size.width * distanceFraction / 2);
        int dy = (int) (size.height * distanceFraction / 2);
        switch (direction) {
            case UP -> { y1 = size.height - marginY; y2 = Math.max(marginY, y1 - 2 * dy); }
            case DOWN -> { y1 = marginY; y2 = Math.min(size.height - marginY, y1 + 2 * dy); }
            case LEFT -> { x1 = size.width - marginX; x2 = Math.max(marginX, x1 - 2 * dx); }
            case RIGHT -> { x1 = marginX; x2 = Math.min(size.width - marginX, x1 + 2 * dx); }
        }
        Sequence sequence = new Sequence(finger, 0)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), new Point(x1, y1)))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), new Point(x2, y2)))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(sequence));
    }

    public boolean scrollIntoView(By locator, Direction direction, int maxSwipes) {
        for (int i = 0; i < maxSwipes; i++) {
            for (WebElement element : driver.findElements(locator)) if (element.isDisplayed()) return true;
            swipe(direction);
        }
        return driver.findElements(locator).stream().anyMatch(WebElement::isDisplayed);
    }
}
