package Features;

import Pages.HomePageLoc;
import Pages.P02_User_LoginLoc;
import Pages.P04_Course_BrowsingLoc;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.time.Duration;

public class F04_Course_Browsing {
    ChromeDriver driver;
    WebDriverWait wait;
    HomePageLoc HLoc;
    P04_Course_BrowsingLoc CBLoc;
    P02_User_LoginLoc LoginLoc;
    @BeforeMethod
    void  setup(){
        driver = new ChromeDriver();
        HLoc = new HomePageLoc(driver);
        CBLoc = new P04_Course_BrowsingLoc(driver);
        LoginLoc = new P02_User_LoginLoc(driver);
        driver.get("https://eyouthlearning.com/");
        driver.manage().window().maximize();
    }
    @Test
    void browse_Courses(){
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
        //click course btn
        wait.until(ExpectedConditions.elementToBeClickable(CBLoc.coursebtn));
        CBLoc.CourseBtn();
        //select categories ( Price , Delivery method, category)
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(CBLoc.price));
        CBLoc.Price();

        wait.until(ExpectedConditions.elementToBeClickable(CBLoc.deliverymethod));
        CBLoc.DeliveryMethod();

        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(CBLoc.viewmore));
        Actions action = new Actions(driver);
        action.moveToElement(CBLoc.ViewMore()).click().perform();

        WebElement Category = wait.until(ExpectedConditions.elementToBeClickable(CBLoc.category));
        CBLoc.Category();

        //Assertion ( title , price ,  delivery method)
        CBLoc.ValidAsserton();


}

@Test
    void  ValidateCourseNavigate(){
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

    //click course btn
    wait.until(ExpectedConditions.elementToBeClickable(CBLoc.coursebtn));
    CBLoc.CourseBtn();
    //select categories ( Price , Delivery method, category)
    wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    wait.until(ExpectedConditions.elementToBeClickable(CBLoc.price));
    CBLoc.Price();

    wait.until(ExpectedConditions.elementToBeClickable(CBLoc.deliverymethod));
    CBLoc.DeliveryMethod();

    wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    wait.until(ExpectedConditions.elementToBeClickable(CBLoc.viewmore));
    Actions action = new Actions(driver);
    action.moveToElement(CBLoc.ViewMore()).click().perform();

    WebElement Category = wait.until(ExpectedConditions.elementToBeClickable(CBLoc.category));
    CBLoc.Category();
    //click on first course
    wait = new WebDriverWait(driver,Duration.ofSeconds(5));
    wait.until(ExpectedConditions.elementToBeClickable(CBLoc.firstcourse));
    CBLoc.FirstCourse();

    //Assertion
    wait.until(ExpectedConditions.visibilityOfElementLocated(CBLoc.assert2));
    CBLoc.ValidAsserton2();
}
}

