package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {

    protected WebDriver driver;
    private final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        // Selenium 3 + Java 8 style constructor (timeout in seconds)
        this.wait = new WebDriverWait(driver, 10);
    }

    protected void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    protected void type(WebElement element, String text) {
        WebElement el = wait.until(ExpectedConditions.visibilityOf(element));
        el.clear();
        el.sendKeys(text);
    }

    protected void waitForVisible(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    // ========== SPA-SPECIFIC METHODS ==========

    /**
     * Wait for a component/element to be visible (for SPA component transitions)
     * Use this instead of URL checks to verify navigation in SPA
     */
    protected void waitForComponentVisibility(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Wait for a component/element to be visible with custom timeout
     */
    protected void waitForComponentVisibility(WebElement element, int seconds) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        customWait.until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Wait for a component/element to become invisible (useful for component transitions)
     */
    protected void waitForElementInvisibility(WebElement element) {
        wait.until(ExpectedConditions.invisibilityOf(element));
    }

    /**
     * Check if an element is visible (for component verification)
     * Returns true if element is visible, false otherwise
     */
    protected boolean isElementVisible(WebElement element) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Wait for Angular to finish rendering (if Angular is detected)
     * This helps ensure components are fully loaded before interaction
     */
    protected void waitForAngularReady() {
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
     * Wait for component to load (combines visibility check + Angular ready)
     * Recommended method for SPA component navigation
     */
    protected void waitForComponentToLoad(WebElement componentIdentifier) {
        waitForComponentVisibility(componentIdentifier);
        waitForAngularReady();
    }

    /**
     * Verify if a component is currently displayed
     * Use this in step definitions to verify navigation succeeded
     */
    protected boolean isComponentDisplayed(WebElement componentIdentifier) {
        return isElementVisible(componentIdentifier);
    }
}


