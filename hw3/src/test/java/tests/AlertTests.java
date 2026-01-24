package tests;

import io.qameta.allure.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.AlertsPage;

@Listeners({io.qameta.allure.testng.AllureTestNg.class})
@Epic("Web Interaction")
@Feature("Alert Handling")
public class AlertTests {
    private WebDriver driver;
    private AlertsPage alertsPage;

    @BeforeMethod
    public void setUp() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();

        alertsPage = new AlertsPage(driver);
    }

    @Test(description = "Verify Alert with Textbox functionality")
    @Severity(SeverityLevel.NORMAL)
    @Story("User enters name in alert box")
    @Description("Navigate to alerts page, trigger prompt, enter name, and verify output text.")
    public void AlertElements() {
        alertsPage.navigateToAlertsPage();
        alertsPage.clickAlertWithTextbox();
        alertsPage.clickPromptButton();

        String name = "Giorgi Gogochishvili";
        alertsPage.handleAlert(name);

        String actualText = alertsPage.getResultText();
        Assert.assertEquals(actualText, "Hello " + name + " How are you today");
        System.out.println("Assert Successful");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}