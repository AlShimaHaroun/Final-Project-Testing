package Features;

import Pages.HomePageLoc;
import Pages.P02_User_LoginLoc;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.time.Duration;

public class F02_User_Login {
    ChromeDriver driver;
    WebDriverWait wait;
    HomePageLoc HLoc;
    P02_User_LoginLoc LoginLoc;
    @BeforeMethod
    void setup(){
        driver = new ChromeDriver();
        HLoc = new HomePageLoc(driver);
        LoginLoc = new P02_User_LoginLoc(driver);
        driver.get("https://eyouthlearning.com/");
        driver.manage().window().maximize();
    }
    @Test
    void  ValidLoginTest(){
        //convert to english and click on signin
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(
                HLoc.langicon1)).click();
        HLoc.LangIcon2();
        HLoc.LangIcon3();
        HLoc.Signin_Btn();
        //sign in with valid username and password
        wait= new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(LoginLoc.username));
        LoginLoc.UserName("shimaezz29");

        wait.until(ExpectedConditions.elementToBeClickable(LoginLoc.password));
        LoginLoc.Password("1234567@");
        LoginLoc.SignIn();

        //Assertion
        wait= new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(LoginLoc.assert1));
        LoginLoc.ValidAssert();

    }
    @Test
    void  LoginWithgoogleAcc(){
        //convert to english and click join us
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(
                HLoc.langicon1)).click();
        HLoc.LangIcon2();
        HLoc.LangIcon3();
        HLoc.Signin_Btn();
        //click google acc
         wait.until(ExpectedConditions.elementToBeClickable(LoginLoc.googleaccbtn));
         LoginLoc.GoogleAccBtn();
        //switch window
        LoginLoc.Switch();
        //Aassrtion
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement y = wait.until(ExpectedConditions.presenceOfElementLocated(LoginLoc.assert2));
        LoginLoc.ValidAssert2();
    }

    @Test
    void  InvalidLogin(){
        //negative scenario
        //convert to english and click join us
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(
                HLoc.langicon1)).click();
        HLoc.LangIcon2();
        HLoc.LangIcon3();
        HLoc.Signin_Btn();

        //sign in with valid username and Invalid password
        wait= new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(LoginLoc.username));
        LoginLoc.UserName("shimaezz29");

        WebElement password = wait.until(ExpectedConditions.elementToBeClickable(LoginLoc.password));
        LoginLoc.Password("1234987621");
        LoginLoc.SignIn();

        //Assertion
        wait= new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(LoginLoc.assert1));
        LoginLoc.ValidAssert();


    }
    @AfterMethod(enabled = false)
    void  close(){
        driver.quit();
    }



}
