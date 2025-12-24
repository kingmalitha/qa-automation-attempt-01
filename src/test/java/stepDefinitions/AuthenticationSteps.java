package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pageObjects.LoginPage;
import utilities.ConfigReader;
import utilities.DriverManager;

public class AuthenticationSteps {

    private final WebDriver driver;
    private final LoginPage loginPage;

    public AuthenticationSteps() {
        this.driver = DriverManager.getDriver();
        this.loginPage = new LoginPage(driver);
    }

    @Given("user navigates to login page")
    public void user_navigates_to_login_page() {
        loginPage.navigateToLoginPage();
    }

    @When("user logs in with configured credentials")
    public void user_logs_in_with_configured_credentials() {
        String username = ConfigReader.getProperty("login.username");
        String password = ConfigReader.getProperty("login.password");
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }
}




