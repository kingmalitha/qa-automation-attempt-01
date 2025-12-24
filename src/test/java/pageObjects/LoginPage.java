package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import pageObjects.locators.LoginPageLocators;
import utilities.ConfigReader;

/**
 * LoginPage - Represents the login component in the SPA
 * In SPAs, this is typically the initial component shown before authentication
 */
public class LoginPage extends BasePage {

    @FindBy(id = "username")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    // Try common submit selectors – adjust if your page uses a specific id later
    @FindBy(css = "button[type='submit'], input[type='submit']")
    private WebElement loginButton;

    // SPA Component Identifier - Unique element that identifies this component
    // Adjust this selector based on your actual login component structure
    // Options: [data-component='login'], .login-container, #login-form, etc.
    @FindBy(css = "[data-component='login'], .login-container, #login-form, form")
    private WebElement loginComponentIdentifier;

    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    /**
     * Navigate to the application (SPA loads, login component should be visible)
     */
    public void navigateToLoginPage() {
        String baseUrl = ConfigReader.getProperty("base.url");
        if (baseUrl == null || baseUrl.trim().isEmpty()) {
            baseUrl = "http://129.150.63.170/";
        }
        driver.get(baseUrl);
        // Wait for login component to be visible (SPA pattern)
        waitForComponentToLoad(loginComponentIdentifier);
    }

    public void enterUsername(String username) {
        type(usernameInput, username);
    }

    public void enterPassword(String password) {
        type(passwordInput, password);
    }

    public void clickLogin() {
        click(loginButton);
        // After clicking login, wait for Angular to process (SPA pattern)
        waitForAngularReady();
    }

    /**
     * Verify login component is currently displayed (SPA pattern)
     * Use this to verify we're on the login component
     */
    public boolean isLoginComponentDisplayed() {
        return isComponentDisplayed(loginComponentIdentifier);
    }

    /**
     * Wait for login component to load (SPA pattern)
     */
    public void waitForLoginComponentToLoad() {
        waitForComponentToLoad(loginComponentIdentifier);
    }
}




