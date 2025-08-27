package homePage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class objects {
    WebDriver driver;

    // Constructor to initialize elements
    public objects(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ========== Locators ==========
    @FindBy(name = "username")
    public WebElement usernameField;

    @FindBy(name = "password")
    public WebElement passwordField;

    @FindBy(css = "button[type='submit']")
    public WebElement loginButton;

    @FindBy(css = "p.oxd-alert-content-text")
    public WebElement errorMessage;

    @FindBy(xpath = "//h6[text()='Dashboard']")
    public WebElement dashboardHeader;

    public objects() {

    }
}
