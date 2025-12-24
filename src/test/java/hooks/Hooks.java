package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utilities.DriverManager;

public class Hooks {

    @Before
    public void setUp() {
        // Initialize browser before each scenario (headless flag is resolved internally)
        DriverManager.initDriver();
    }

    @After
    public void tearDown() {
        // Clean up browser after each scenario
        DriverManager.quitDriver();
    }
}

