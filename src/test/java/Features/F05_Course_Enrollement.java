package Features;

import Pages.HomePageLoc;
import Pages.P02_User_LoginLoc;
import Pages.P04_Course_BrowsingLoc;
import Pages.P05_Course_EnrollementLoc;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.time.Duration;

public class F05_Course_Enrollement {
    ChromeDriver driver;
    WebDriverWait wait;
    HomePageLoc HLoc;
    P02_User_LoginLoc LoginLoc;
    P04_Course_BrowsingLoc CBLoc;
    P05_Course_EnrollementLoc CELoc;
    @BeforeMethod
    void  setup(){
        driver = new ChromeDriver();
        HLoc = new HomePageLoc(driver);
        LoginLoc = new P02_User_LoginLoc(driver);
        CBLoc = new P04_Course_BrowsingLoc(driver);
        CELoc = new P05_Course_EnrollementLoc(driver);
        driver.get("https://eyouthlearning.com/");
        driver.manage().window().maximize();
    }
    @Test
    void valid_Enroll(){
        //convert to english and click on signin
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(
                HLoc.langicon1)).click();
        HLoc.LangIcon2();
        HLoc.LangIcon3();
        HLoc.Signin_Btn();

        // login
        wait= new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(LoginLoc.username));
        LoginLoc.UserName("shimaezz29");

        wait.until(ExpectedConditions.elementToBeClickable(LoginLoc.password));
        LoginLoc.Password("1234567@");
        LoginLoc.SignIn();

        //Assertion of login
        wait= new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(LoginLoc.assert1));
        LoginLoc.ValidAssert();


        //click course btn
        wait.until(ExpectedConditions.elementToBeClickable(CBLoc.coursebtn));
        CBLoc.CourseBtn();

        //select categories ( Price Free)
        wait.until(ExpectedConditions.elementToBeClickable(CELoc.freepricebtn));
        CELoc.FreePriceBtn();

       // Click Enroll
        wait=new WebDriverWait(driver,Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(CELoc.enrollbtn));
        Actions action = new Actions(driver);
        action.moveToElement(CELoc.EnrollBtn()).click().perform();

        //Assertion
        wait.until(ExpectedConditions.presenceOfElementLocated(CELoc.assert1));
       CELoc.ValidateAssertion();



}
@Test
    void ValidatePaymentGateway(){
    //convert to english and click on signin
    wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    wait.until(ExpectedConditions.elementToBeClickable(
            HLoc.langicon1)).click();
    HLoc.LangIcon2();
    HLoc.LangIcon3();
    HLoc.Signin_Btn();

    // login
    wait= new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.elementToBeClickable(LoginLoc.username));
    LoginLoc.UserName("shimaezz29");

    wait.until(ExpectedConditions.elementToBeClickable(LoginLoc.password));
    LoginLoc.Password("1234567@");
    LoginLoc.SignIn();

    //Assertion of login
    wait= new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.presenceOfElementLocated(LoginLoc.assert1));
    LoginLoc.ValidAssert();

    //click course btn
    wait.until(ExpectedConditions.elementToBeClickable(CBLoc.coursebtn));
    CBLoc.CourseBtn();

    //select categories ( Price Paid)
    WebElement Price = wait.until(ExpectedConditions.elementToBeClickable(CELoc.paidprice));
    CELoc.PaidPriceBtn();

    // Click Enroll
    wait=new WebDriverWait(driver,Duration.ofSeconds(5));
    wait.until(ExpectedConditions.visibilityOfElementLocated(CELoc.enrollbtn));
    Actions action = new Actions(driver);
    action.moveToElement(CELoc.EnrollBtn()).click().perform();

    //Assertion
    wait = new WebDriverWait(driver,Duration.ofSeconds(5));
    wait.until(ExpectedConditions.urlContains("payment"));
    CELoc.ValidateAssrtionURL();
}

@Test
    void ValidateDashboard() {
//convert to english and click on signin
    wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    wait.until(ExpectedConditions.elementToBeClickable(
            HLoc.langicon1)).click();
    HLoc.LangIcon2();
    HLoc.LangIcon3();
    HLoc.Signin_Btn();

    // login
    wait= new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.elementToBeClickable(LoginLoc.username));
    LoginLoc.UserName("shimaezz29");

    wait.until(ExpectedConditions.elementToBeClickable(LoginLoc.password));
    LoginLoc.Password("1234567@");
    LoginLoc.SignIn();

    //Assertion of login
    wait= new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.presenceOfElementLocated(LoginLoc.assert1));
    LoginLoc.ValidAssert();

    //click on username and mycourse
    wait.until(ExpectedConditions.elementToBeClickable(CELoc.userbtn));
    CELoc.UserNameBtn();
    CELoc.MyCourseBtn();
    wait.until(ExpectedConditions.elementToBeClickable(CELoc.userbtn));
    CELoc.UserNameBtn();
    CELoc.MyCourseBtn();

    //Assertion
     wait.until(ExpectedConditions.visibilityOfElementLocated(CELoc.assert2));
     CELoc.ValidateAssertcourse();
}

@AfterMethod(enabled = false)
    void close(){
        driver.quit();
}
}
