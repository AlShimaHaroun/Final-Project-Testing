package Features;

import Pages.HomePageLoc;
import Pages.P03_Password_ResetLoc;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.time.Duration;

public class F03_Password_Reset {
    ChromeDriver driver;
    WebDriverWait wait;
    HomePageLoc HLoc;
    P03_Password_ResetLoc PassLoc;
    @BeforeMethod
    void  setup(){
        driver = new ChromeDriver();
        HLoc  = new HomePageLoc(driver);
        PassLoc = new P03_Password_ResetLoc(driver);
        driver.get("https://eyouthlearning.com/");
        driver.manage().window().maximize();
    }
    @Test
    void Validate_Password_Reset(){
        //convert to english and click on signin
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(
                HLoc.langicon1)).click();
        HLoc.LangIcon2();
        HLoc.LangIcon3();
        HLoc.Signin_Btn();
        //click on forgot password
        wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(PassLoc.forgetpass));
        PassLoc.Forget_Pass();

        //enter email
        wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(PassLoc.email));
        PassLoc.Email("alshimaaharoun133@gmail.com");
        //click get password btn
        PassLoc.GetPassBtn();
        //Assertion
        wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(PassLoc.assert1));
        PassLoc.ValidAssert();
    }

@Test
    void login_with_newpass(){
    //convert to english and click on signin
    wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    wait.until(ExpectedConditions.elementToBeClickable(
            HLoc.langicon1)).click();
    HLoc.LangIcon2();
    HLoc.LangIcon3();
    HLoc.Signin_Btn();
    // login with valid email and new password
    wait = new WebDriverWait(driver,Duration.ofSeconds(10));
    wait.until(ExpectedConditions.elementToBeClickable(PassLoc.username));
    //Actions actions = new Actions(driver);
    //actions.moveToElement(PassLoc.ActionEmail()).click().perform();
    PassLoc.UserName("alshimaaharoun133@gmail.com");

    wait.until(ExpectedConditions.elementToBeClickable(PassLoc.newpass));
    PassLoc.NewPass("shima12345");
    PassLoc.SignINBtn();
    //Assertion
    wait.until(ExpectedConditions.presenceOfElementLocated(PassLoc.assert2));
    PassLoc.ValidAssert2();
}
    }

