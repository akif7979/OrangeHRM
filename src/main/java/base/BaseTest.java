package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class BaseTest {

    protected WebDriver driver;

    @BeforeSuite
    public void beforeSuiteSetup() {
        // Runs once before all tests
        System.out.println("Starting Test Suite Execution...");
        ConfigReader.loadProperties("src/test/resources/config.properties");
    }

    @BeforeMethod
    public void setup() {
        // Initialize WebDriver before each test
        driver = DriverFactory.getDriver(ConfigReader.getProperty("browser"));
        driver.manage().window().maximize();
        driver.get(ConfigReader.getProperty("baseUrl"));
    }

    @AfterMethod
    public void teardown() {
        // Quit driver after each test
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite
    public void afterSuiteCleanup() {
        // Runs once after all tests
        System.out.println("Test Suite Execution Completed.");
    }
}