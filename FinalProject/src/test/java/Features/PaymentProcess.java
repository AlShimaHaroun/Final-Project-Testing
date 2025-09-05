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


public class PaymentProcess {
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
        LP.convert_to_english();
        LP.login();
    }

    @Test
    void vallidate_Payment_Methods(){
        CP.enroll_to_paid_course("1");
        COP.payment_methods_popUp_window();
    }

    @Test
    void Validate_card_information_form(){
        CP.enroll_to_paid_course("1");
        COP.payment_methods_popUp_window();
        COP.card_information_form();
    }
}
