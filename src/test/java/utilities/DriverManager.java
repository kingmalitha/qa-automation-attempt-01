package utilities;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverManager {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriverManager() {
        // Utility class
    }

    public static void initDriver() {
        if (driver.get() == null) {
            WebDriverManager.chromedriver().setup();

            boolean headless = resolveHeadlessFlag();

            ChromeOptions options = new ChromeOptions();
            if (headless) {
                // Use standard headless mode compatible with older Chrome/Java combos
                options.addArguments("--headless");
                options.addArguments("--disable-gpu");
                options.addArguments("--window-size=1920,1080");
            }
            driver.set(new ChromeDriver(options));
        }
    }

    private static boolean resolveHeadlessFlag() {
        // 1. System property override: -Dheadless=false or -Dheadless=true
        String systemProp = System.getProperty("headless");
        if (systemProp != null && !systemProp.trim().isEmpty()) {
            return Boolean.parseBoolean(systemProp.trim());
        }

        // 2. Fallback to config.properties (headless=true/false)
        String fromConfig = ConfigReader.getProperty("headless");
        if (fromConfig != null && !fromConfig.trim().isEmpty()) {
            return Boolean.parseBoolean(fromConfig.trim());
        }

        // 3. Default: headless = true
        return true;
    }

    public static WebDriver getDriver() {
        if (driver.get() == null) {
            throw new IllegalStateException("WebDriver is not initialized. Call initDriver() first.");
        }
        return driver.get();
    }

    public static void quitDriver() {
        WebDriver webDriver = driver.get();
        if (webDriver != null) {
            webDriver.quit();
            driver.remove();
        }
    }
}


