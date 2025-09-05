package StepDefs;

import Pages.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class AddToCart {
    ChromeDriver driver;
    SoftAssert soft;
    WebDriverWait wait;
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

        //open browser and go to website
        driver.get("https://eyouthlearning.com/");
        driver.manage().window().maximize();

        //login
        LP.convert_to_english();
        LP.login();
    }
    @Test
    void adding_courses_to_the_cart(){
        CP.enroll_to_paid_course("1");
        COP.course_added_to_cart(true);
    }
    @Test
    void cart_icon_increases_by_one (){
        CP.enroll_to_paid_course("1");
        COP.check_counter_container("1");

        CP.add_another_course_To_cart("2");
        COP.check_counter_container("2");
    }

    @Test
    void prevent_duplicate_courses(){
        CP.enroll_to_paid_course("2");
        COP.check_counter_container("1");

        CP.add_another_course_To_cart("1");
        COP.check_counter_container("1");
    }
    @Test
    void enroll_directly_for_free_courses(){
        CP.enroll_to_free_courses(2);
        Assert.assertTrue(driver.findElement(By.linkText("Progress")).isDisplayed());
    }
    @Test
    void remove_courses(){
        CP.enroll_to_paid_course("1");
        CP.remove_course();
        //COP.course_added_to_cart(false);
    }
}
