package pageObjects.locators;

import org.openqa.selenium.By;

public class LoginPageLocators {

    private LoginPageLocators() {
        // constants only
    }

    public static final By USERNAME_FIELD = By.id("username");
    public static final By PASSWORD_FIELD = By.id("password");
    public static final By LOGIN_BUTTON = By.cssSelector("button[type='submit'], input[type='submit']");
}




