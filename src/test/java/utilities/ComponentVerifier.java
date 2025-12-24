package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Utility for verifying SPA components/pages are displayed
 * Since SPAs don't change URLs, we verify components by element visibility
 */
public class ComponentVerifier {

    private ComponentVerifier() {
        // Utility class - prevent instantiation
    }

    /**
     * Verify a component is currently displayed by checking for its identifier element
     * 
     * @param driver WebDriver instance
     * @param componentIdentifier Locator for the component's unique identifier element
     * @return true if component is visible, false otherwise
     */
    public static boolean isComponentDisplayed(WebDriver driver, By componentIdentifier) {
        return WaitUtility.isElementVisible(driver, componentIdentifier);
    }

    /**
     * Verify a component is currently displayed by checking for its identifier element
     * 
     * @param driver WebDriver instance
     * @param componentIdentifier WebElement that uniquely identifies the component
     * @return true if component is visible, false otherwise
     */
    public static boolean isComponentDisplayed(WebDriver driver, WebElement componentIdentifier) {
        try {
            WaitUtility.waitForElementToBeVisible(driver, componentIdentifier, 5);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Wait for component to be displayed and verify it
     * Throws exception if component doesn't appear within timeout
     * 
     * @param driver WebDriver instance
     * @param componentIdentifier Locator for the component's unique identifier
     * @param timeoutSeconds Timeout in seconds
     */
    public static void verifyComponentIsDisplayed(WebDriver driver, By componentIdentifier, int timeoutSeconds) {
        WaitUtility.waitForSPAComponentToLoad(driver, componentIdentifier, timeoutSeconds);
    }

    /**
     * Wait for component to be displayed and verify it (default 10 seconds timeout)
     */
    public static void verifyComponentIsDisplayed(WebDriver driver, By componentIdentifier) {
        verifyComponentIsDisplayed(driver, componentIdentifier, 10);
    }

    /**
     * Verify component transition (old component disappears, new component appears)
     * Useful for verifying navigation in SPA
     * 
     * @param driver WebDriver instance
     * @param oldComponent Locator for the component that should disappear
     * @param newComponent Locator for the component that should appear
     * @param timeoutSeconds Timeout in seconds
     */
    public static void verifyComponentTransition(WebDriver driver, By oldComponent, By newComponent, int timeoutSeconds) {
        // Wait for old component to disappear
        WaitUtility.waitForElementInvisibility(driver, oldComponent, timeoutSeconds);
        // Wait for new component to appear
        WaitUtility.waitForSPAComponentToLoad(driver, newComponent, timeoutSeconds);
    }

    /**
     * Verify component transition (default 10 seconds timeout)
     */
    public static void verifyComponentTransition(WebDriver driver, By oldComponent, By newComponent) {
        verifyComponentTransition(driver, oldComponent, newComponent, 10);
    }
}
