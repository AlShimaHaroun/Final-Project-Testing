package StepDefs;
import Pages.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class CourseReview {
    ChromeDriver driver;
    SoftAssert soft;
    P01_LoginPage LP;
    P02_CoursesPage CP;
    P03_CheckoutPage COP;
    @BeforeMethod
    void setup(){
        soft = new SoftAssert();
        driver = new ChromeDriver();

        CP = new P02_CoursesPage(driver);
        LP = new P01_LoginPage(driver);
        COP = new P03_CheckoutPage(driver);


        driver.get("https://eyouthlearning.com/");
        driver.manage().window().maximize();
        LP.convert_to_english();
        LP.login();
    }

    @Test
    void validate_review_on_the_course_page(){
        driver.findElement(By.linkText("Courses")).click();
        Assert.assertTrue(driver.findElement(By.className("MuiRating-root")).isDisplayed());
    }
    @Test
    void vallidate_course_rating(){
        CP.enroll_to_free_courses(2);
        driver.findElement(By.linkText("Add Your Review")).click();
//
        driver.findElement(By.id("topic")).sendKeys("course was very useful for me");
        Assert.assertTrue(driver.findElement(By.className("MuiRating-root")).isDisplayed());
    }
}
