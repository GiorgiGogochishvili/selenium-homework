import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


import java.time.Duration;

public class CommandsTest {
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = new EdgeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void DynamicElements() {
        driver.get("http://the-internet.herokuapp.com/dynamic_controls");


        WebElement enableButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Enable']"))
        );
        enableButton.click();


        WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("message"))
        );

        if (message.isDisplayed()) {
            System.out.println("Message is visible.");
        } else {
            System.out.println("Message is not visible");
        }


        WebElement disableButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Disable']"))
        );
        if (disableButton.isDisplayed()) {
            System.out.println("Disable button is now visible.");
        }
        if (disableButton.isDisplayed() && disableButton.getText().equals("Disable")) {
            System.out.println("Button text changed successfully");
        }

        WebElement InputField = driver.findElement(By.xpath("//input[@type='text']"));
        InputField.sendKeys("Bootcamp");
        wait.until(ExpectedConditions.attributeToBe(InputField, "value", "Bootcamp"));
        InputField.clear();
        System.out.printf("Text Cleared");
    }

    @Test
    public void CheckColumns(){
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");

        WebElement columna = driver.findElement(By.id("column-a"));
        WebElement columnb = driver.findElement(By.id("column-b"));

        int Ya = columna.getLocation().getY();
        int Yb = columnb.getLocation().getY();

        if(Ya == Yb){
            System.out.println("Columns A and B aligned successfully");
        }
    }



    @AfterMethod
    public void tearDown() {
            driver.quit();
    }
}