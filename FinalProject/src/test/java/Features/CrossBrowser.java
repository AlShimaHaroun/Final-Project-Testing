package StepDefs;
import Pages.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class CrossBrowser {
    ChromeDriver cdriver;
    FirefoxDriver fdriver;
    EdgeDriver edriver;
    SafariDriver sdriver;

    P01_LoginPage LP;
    P02_CoursesPage CP;
    P03_CheckoutPage COP;

    @BeforeMethod
    void setup(){


}
    @Test
    void Validate_chrome_driver(){
        cdriver = new ChromeDriver();
        cdriver.get("https://eyouthlearning.com/");
        cdriver.manage().window().maximize();
        cdriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        LP = new P01_LoginPage(cdriver);
        CP = new P02_CoursesPage(cdriver);
        COP = new P03_CheckoutPage(cdriver);

        LP.convert_to_english();
        LP.login();

        CP.enroll_to_paid_course("1");
        COP.course_added_to_cart(true);

}
    @Test
    void Validate_FireFox_driver(){
        fdriver = new FirefoxDriver();
        fdriver.get("https://eyouthlearning.com/");
        fdriver.manage().window().maximize();
        fdriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        LP = new P01_LoginPage(fdriver);
        CP = new P02_CoursesPage(fdriver);
        COP = new P03_CheckoutPage(fdriver);

        LP.convert_to_english();
        LP.login();

        CP.enroll_to_paid_course("1");
        COP.course_added_to_cart(true);


    }
    @Test
    void Validate_Edge_driver(){
        edriver = new EdgeDriver();
        edriver.get("https://eyouthlearning.com/");
        edriver.manage().window().maximize();
        edriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));


        LP = new P01_LoginPage(edriver);
        CP = new P02_CoursesPage(edriver);
        COP = new P03_CheckoutPage(edriver);

        LP.convert_to_english();
        LP.login();

        CP.enroll_to_paid_course("1");
        COP.course_added_to_cart(true);

    }
    @Test
    void Validate_Safari_driver(){
        sdriver = new SafariDriver();
        sdriver.get("https://eyouthlearning.com/");
        sdriver.manage().window().maximize();
        sdriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));


        LP = new P01_LoginPage(sdriver);
        CP = new P02_CoursesPage(sdriver);
        COP = new P03_CheckoutPage(sdriver);

        LP.convert_to_english();
        LP.login();

        CP.enroll_to_paid_course("1");
        COP.course_added_to_cart(true);

    }
}
