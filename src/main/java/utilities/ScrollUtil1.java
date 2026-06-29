package utilities;

import java.time.Duration;
import java.util.Collections;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;


public class ScrollUtil1 {

    /**
     * Scroll until text is visible using UiScrollable
     */
    public static WebElement scrollToTextByAndroidUIAutomator(String text,
            AndroidDriver driver) {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true).instance(0))"
                                + ".scrollIntoView(new UiSelector().textContains(\""
                                + text + "\").instance(0))"));
    }
    /**
     * Scroll until element is found
     */
    public static WebElement scrollToElement(By by,
            AndroidDriver driver) {
        WebElement element = null;
        int maxScrolls = 10;
        Dimension size = driver.manage().window().getSize();
        int centerX = size.width / 2;
        int startY = (int) (size.height * 0.85);
        int endY = (int) (size.height * 0.15);
        for (int i = 0; i < maxScrolls; i++) {
            try {
                element = driver.findElement(by);
                return element;
            } catch (NoSuchElementException e) {
                System.out.println("Element not found. Scrolling "
                        + (i + 1));
                swipe(driver, centerX, startY, centerX, endY);
            }
        }
        return element;
    }
    /**
     * Scroll Down (Single Swipe)
     */
    public static void scrollDown(AndroidDriver driver) {
        Dimension size = driver.manage().window().getSize();
        int centerX = size.width / 2;
        int startY = (int) (size.height * 0.80);
        int endY = (int) (size.height * 0.20);
        swipe(driver, centerX, startY, centerX, endY);
    }
    /**
     * Generic swipe using W3C Actions
     */
    public static void swipe(AndroidDriver driver,
                             int fromX,
                             int fromY,
                             int toX,
                             int toY) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                fromX,
                fromY));
        swipe.addAction(finger.createPointerDown(
                PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(
                Duration.ofMillis(600),
                PointerInput.Origin.viewport(),
                toX,
                toY));
        swipe.addAction(finger.createPointerUp(
                PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(swipe));
    }
    /**
     * Scroll Up multiple times
     */
    public static void scrollUp(int swipeCount,
            AndroidDriver driver) {
        Dimension size = driver.manage().window().getSize();
        int centerX = size.width / 2;
        int startY = (int) (size.height * 0.80);
        int endY = (int) (size.height * 0.20);
        for (int i = 0; i < swipeCount; i++) {
            swipe(driver, centerX, startY, centerX, endY);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
    /**
     * Scroll Down multiple times
     */
    public static void scrollDown(int swipeCount,
            AndroidDriver driver) {
        Dimension size = driver.manage().window().getSize();
        int centerX = size.width / 2;
        int startY = (int) (size.height * 0.20);
        int endY = (int) (size.height * 0.80);
        for (int i = 0; i < swipeCount; i++) {
            swipe(driver, centerX, startY, centerX, endY);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

