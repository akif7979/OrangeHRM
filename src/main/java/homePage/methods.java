package homePage;

import org.openqa.selenium.WebDriver;

public class methods extends objects{
    private WebDriver driver;
    private methods homePage;

    public methods(WebDriver driver) {
        super();
        this.driver = driver;
        homePage = new methods(driver);
    }

    public void enterUsername(String username) {
        homePage.usernameField.clear();
        homePage.usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        homePage.passwordField.clear();
        homePage.passwordField.sendKeys(password);
    }

    public void clickLoginButton() {
        homePage.loginButton.click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
}
