package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Centralized wait operations utility
 * Prevents duplication of wait logic across the framework
 */
public class WaitUtility {

    private WaitUtility() {
        // Utility class - prevent instantiation
    }

    /**
     * Wait for element to be visible by locator
     */
    public static void waitForElementToBeVisible(WebDriver driver, By locator, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Wait for element to be visible by locator (default 10 seconds)
     */
    public static void waitForElementToBeVisible(WebDriver driver, By locator) {
        waitForElementToBeVisible(driver, locator, 10);
    }

    /**
     * Wait for element to be clickable by locator
     */
    public static void waitForElementToBeClickable(WebDriver driver, By locator, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Wait for element to be clickable by locator (default 10 seconds)
     */
    public static void waitForElementToBeClickable(WebDriver driver, By locator) {
        waitForElementToBeClickable(driver, locator, 10);
    }

    /**
     * Wait for element to be clickable (WebElement)
     */
    public static void waitForElementToBeClickable(WebDriver driver, WebElement element, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Wait for element to be clickable (WebElement, default 10 seconds)
     */
    public static void waitForElementToBeClickable(WebDriver driver, WebElement element) {
        waitForElementToBeClickable(driver, element, 10);
    }

    /**
     * Wait for alert to be present
     */
    public static void waitForAlertPresent(WebDriver driver, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.alertIsPresent());
    }

    /**
     * Wait for alert to be present (default 10 seconds)
     */
    public static void waitForAlertPresent(WebDriver driver) {
        waitForAlertPresent(driver, 10);
    }

    /**
     * Wait for element to become invisible
     */
    public static void waitForElementInvisibility(WebDriver driver, By locator, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Wait for element to become invisible (default 10 seconds)
     */
    public static void waitForElementInvisibility(WebDriver driver, By locator) {
        waitForElementInvisibility(driver, locator, 10);
    }

    /**
     * Wait for element to become invisible (WebElement)
     */
    public static void waitForElementInvisibility(WebDriver driver, WebElement element, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.invisibilityOf(element));
    }

    /**
     * Wait for element to become invisible (WebElement, default 10 seconds)
     */
    public static void waitForElementInvisibility(WebDriver driver, WebElement element) {
        waitForElementInvisibility(driver, element, 10);
    }

    /**
     * Wait for Angular to finish rendering (SPA-specific)
     * Useful for Angular applications where components load dynamically
     */
    public static void waitForAngularReady(WebDriver driver) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            // Check if Angular is present
            Boolean angularReady = (Boolean) js.executeScript(
                "return typeof angular !== 'undefined' && angular.element(document.body).injector() !== undefined"
            );
            
            if (angularReady != null && angularReady) {
                // Wait for Angular to finish all HTTP requests
                js.executeAsyncScript(
                    "var callback = arguments[arguments.length - 1];" +
                    "if (window.angular) {" +
                    "  var $browser = angular.element(document.body).injector().get('$browser');" +
                    "  $browser.notifyWhenNoOutstandingRequests(callback);" +
                    "} else { callback(); }"
                );
            }
        } catch (Exception e) {
            // If Angular is not present or error occurs, continue anyway
            // This allows the framework to work with non-Angular SPAs too
        }
    }

    /**
     * Wait for component to load in SPA (combines visibility + Angular ready)
     * Use this for component navigation in Single Page Applications
     */
    public static void waitForSPAComponentToLoad(WebDriver driver, By componentLocator, int seconds) {
        waitForElementToBeVisible(driver, componentLocator, seconds);
        waitForAngularReady(driver);
    }

    /**
     * Wait for component to load in SPA (default 10 seconds)
     */
    public static void waitForSPAComponentToLoad(WebDriver driver, By componentLocator) {
        waitForSPAComponentToLoad(driver, componentLocator, 10);
    }

    /**
     * Check if element is visible (non-blocking)
     * Returns true if visible, false otherwise
     */
    public static boolean isElementVisible(WebDriver driver, By locator, int seconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Check if element is visible (non-blocking, default 5 seconds)
     */
    public static boolean isElementVisible(WebDriver driver, By locator) {
        return isElementVisible(driver, locator, 5);
    }
}
