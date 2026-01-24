package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PracticeFormPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    // Locators
    private By firstName = By.id("firstName");
    private By lastName = By.id("lastName");
    private By userEmail = By.id("userEmail");
    private By genderMale = By.xpath("//label[text()='Male']");
    private By userNumber = By.id("userNumber");
    private By subjectInput = By.id("subjectsInput");
    private By submitButton = By.id("submit");
    private By hobbiesMusic = By.xpath("//label[text()='Music']");
    private By currentAddress = By.id("currentAddress");
    private By stateInput = By.xpath("//input[@id='react-select-3-input']");
    private By cityInput = By.xpath("//input[@id='react-select-4-input']");
    private By modalContent = By.className("modal-content");

    public PracticeFormPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }

    @Step("Navigate to Practice Form page")
    public void navigateToFormPage() {
        driver.get("https://demoqa.com/automation-practice-form");
    }

    @Step("Fill personal details: {0} {1}, {2}, {3}")
    public void fillPersonalDetails(String fName, String lName, String email, String mobile) {
        // Scroll to ensure visibility
        WebElement subjectElement = wait.until(ExpectedConditions.elementToBeClickable(subjectInput));
        actions.scrollToElement(subjectElement).perform();

        driver.findElement(firstName).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(userEmail).sendKeys(email);
        driver.findElement(genderMale).click();
        driver.findElement(userNumber).sendKeys(mobile);
    }

    @Step("Select subjects: {0} and {1}")
    public void selectSubjects(String sub1, String sub2) {
        WebElement subField = driver.findElement(subjectInput);
        subField.sendKeys(sub1);
        subField.sendKeys(Keys.TAB);
        subField.sendKeys(sub2);
        subField.sendKeys(Keys.TAB);
    }

    @Step("Select hobbies, address, state, and city")
    public void selectAdditionalDetails(String address, String state, String city) {
        WebElement submitBtn = driver.findElement(submitButton);
        actions.scrollToElement(submitBtn).perform();

        driver.findElement(hobbiesMusic).click();
        driver.findElement(currentAddress).sendKeys(address);

        driver.findElement(stateInput).sendKeys(state, Keys.TAB);
        driver.findElement(cityInput).sendKeys(city, Keys.TAB);
    }

    @Step("Submit the form")
    public void submitForm() {
        WebElement submitBtn = driver.findElement(submitButton);

        actions.scrollByAmount(0, submitBtn.getSize().getHeight()).perform();
        submitBtn.click();
    }

    @Step("Verify Modal is visible")
    public void waitForModal() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(modalContent));
    }


    public String getValueByLabel(String label) {
        return driver.findElement(By.xpath("//td[text()='" + label + "']//following-sibling::td")).getText();
    }
}