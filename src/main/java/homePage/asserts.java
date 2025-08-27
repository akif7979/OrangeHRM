package homePage;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class asserts {
    private WebDriver driver;
    private objects homePage;

    public asserts(WebDriver driver) {
        this.driver = driver;
        homePage = new objects(driver);
    }

    public void assertDashboardVisible() {
        Assert.assertTrue(homePage.dashboardHeader.isDisplayed(),
                "❌ Dashboard header is not visible after login.");
    }

    public void assertErrorMessage(String expectedText) {
        String actualText = homePage.errorMessage.getText();
        Assert.assertEquals(actualText, expectedText,
                "❌ Login error message mismatch.");
    }
}
