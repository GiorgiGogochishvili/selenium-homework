package tests;

import io.qameta.allure.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.PracticeFormPage;

@Listeners({io.qameta.allure.testng.AllureTestNg.class})
@Epic("Web Interaction")
@Feature("Form Submission")
public class FormTests {
    private WebDriver driver;
    private PracticeFormPage formPage;

    @BeforeMethod
    public void setUp() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();

        formPage = new PracticeFormPage(driver);
    }

    @Test(description = "Verify Student Registration Form")
    @Severity(SeverityLevel.CRITICAL)
    @Story("User fills registration form")
    @Description("Fill out student form with all details and verify the modal popup data.")
    public void FormElements() {
        formPage.navigateToFormPage();

        formPage.fillPersonalDetails("Shakh", "Rukh", "test@email.com", "1234567890");
        formPage.selectSubjects("Math", "Arts");
        formPage.selectAdditionalDetails("Test Address", "NCR", "Delhi");
        formPage.submitForm();


        formPage.waitForModal();

        Assert.assertEquals(formPage.getValueByLabel("Student Name"), "Shakh Rukh");
        Assert.assertEquals(formPage.getValueByLabel("Student Email"), "test@email.com");
        Assert.assertEquals(formPage.getValueByLabel("Gender"), "Male");
        Assert.assertEquals(formPage.getValueByLabel("Mobile"), "1234567890");

        String subjects = formPage.getValueByLabel("Subjects");
        Assert.assertTrue(subjects.contains("Math"));
        Assert.assertTrue(subjects.contains("Arts"));

        Assert.assertEquals(formPage.getValueByLabel("Hobbies"), "Music");
        Assert.assertEquals(formPage.getValueByLabel("Address"), "Test Address");
        Assert.assertEquals(formPage.getValueByLabel("State and City"), "NCR Delhi");

        System.out.println("Assert Successful");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}