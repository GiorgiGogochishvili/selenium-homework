package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By alertWithTextboxTab = By.xpath("//a[contains(text(),'Alert with Textbox')]");
    private By promptButton = By.xpath("//button[@onclick='promptbox()']");
    private By resultText = By.id("demo1");

    public AlertsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Navigate to Alerts page")
    public void navigateToAlertsPage() {
        driver.get("https://demo.automationtesting.in/Alerts.html");
    }

    @Step("Click on 'Alert with Textbox' tab")
    public void clickAlertWithTextbox() {
        driver.findElement(alertWithTextboxTab).click();
    }

    @Step("Click button to trigger prompt")
    public void clickPromptButton() {
        driver.findElement(promptButton).click();
    }

    @Step("Handle alert: Enter name '{0}' and accept")
    public void handleAlert(String name) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(name);
        alert.accept();
    }

    @Step("Get result text from page")
    public String getResultText() {
        return driver.findElement(resultText).getText();
    }
}