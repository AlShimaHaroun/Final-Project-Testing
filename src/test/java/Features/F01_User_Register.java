package Features;
import Pages.HomePageLoc;
import Pages.P01_User_RegisterLoc;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import java.time.Duration;

public class F01_User_Register {
    WebDriverWait wait;
    ChromeDriver driver;
    P01_User_RegisterLoc RegLoc;
    HomePageLoc HLoc;

    @BeforeMethod
    void setup() {
        driver = new ChromeDriver();
        RegLoc = new P01_User_RegisterLoc(driver);
        HLoc = new HomePageLoc(driver);
        driver.get("https://eyouthlearning.com/");
        driver.manage().window().maximize();


    }

    @Test
    void ValidRegister() {
        //convert to english and click join us
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(
                HLoc.langicon1)).click();
        HLoc.LangIcon2();
        HLoc.LangIcon3();

        //click join us as a participant
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(HLoc.joinus)).click();

       //enter name and username
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(RegLoc.text));
        RegLoc.Name("shima");
        RegLoc.User_Name("shimaezz31");
        //choose country
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.countryinput
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.option)).click();

        // choose gender
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.genderinput
        )).click();
        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.gender
        )).click();


       //choose Government
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.goverinput
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.gover
        )).click();

        //Enter email
        RegLoc.Email("shimaezz31@gmail.com");
        // Enter Phone Number
        RegLoc.Phone_Num("01156407138");
        //Enter Password
        RegLoc.Password("1234567@");
        //Re-Enter Password
        RegLoc.ReEnter_Password("1234567@");
        //CheckBox
        RegLoc.ChecjBox();
        //click create
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        Actions actions = new Actions(driver);
        actions.moveToElement(RegLoc.Create_Btn()).click().perform();


        //Assertion
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.presenceOfElementLocated(RegLoc.assert1));
        RegLoc.ValidAssertReg();
    }

    @Test
    void continue_with_google_account() {
        //convert to english and click join us
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(
                HLoc.langicon1)).click();
        HLoc.LangIcon2();
        HLoc.LangIcon3();
        //click join us as a participant
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(HLoc.joinus)).click();
        //choose google account
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(RegLoc.googleacc)).click();
        //Assertion
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(RegLoc.assert2));
        RegLoc.ValidAssertGoogleAcc();
    }

    @Test
    void InvalidRegister() {
        //Negative Scenario
        //convert to english and click join us
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(
                HLoc.langicon1)).click();
        HLoc.LangIcon2();
        HLoc.LangIcon3();

        //click join us as a participant
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(HLoc.joinus)).click();

        //enter name and invalid username
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(RegLoc.text));
        RegLoc.Name("shima");
        RegLoc.User_Name("@shimaezz");
        //choose country
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.countryinput
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.option)).click();

        // choose gender
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.genderinput
        )).click();
        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.gender
        )).click();

        //choose Government
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.goverinput
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.gover
        )).click();

        //Enter email
        RegLoc.Email("shimaezz29@gmail.com");
        // Enter invalid Phone Number
        RegLoc.Phone_Num("011564");
        //Enter Password
        RegLoc.Password("1234567@");
        //Re-Enter Password
        RegLoc.ReEnter_Password("1234567@");
        //CheckBox
        RegLoc.ChecjBox();
        //click create
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        Actions actions = new Actions(driver);
        actions.moveToElement(RegLoc.Create_Btn()).click().perform();
        //Assertion
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.presenceOfElementLocated(RegLoc.assert1));
        RegLoc.ValidAssertReg();
    }



    @Test
    void RegisterWithExistingEmail() {
        //negative scenario
        //convert to english and click join us
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(
                HLoc.langicon1)).click();
        HLoc.LangIcon2();
        HLoc.LangIcon3();

        //click join us as a participant
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(HLoc.joinus)).click();

        //enter name and username
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(RegLoc.text));
        RegLoc.Name("shima");
        RegLoc.User_Name("shimaezz29");
        //choose country
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.countryinput
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.option)).click();

        // choose gender
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.genderinput
        )).click();
        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.gender
        )).click();

        //choose Government
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.goverinput
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.gover
        )).click();

        //Enter Existing email
        RegLoc.Email("shimaezz28@gmail.com");
        // Enter Phone Number
        RegLoc.Phone_Num("01156407138");
        //Enter Password
        RegLoc.Password("1234567@");
        //Re-Enter Password
        RegLoc.ReEnter_Password("1234567@");
        //CheckBox
        RegLoc.ChecjBox();
        //click create
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        Actions actions = new Actions(driver);
        actions.moveToElement(RegLoc.Create_Btn()).click().perform();

        //Assertion
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.presenceOfElementLocated(RegLoc.assert1));
        RegLoc.ValidAssertReg();


    }

    @Test
    void WeekPassword() {
        //negative scenario
        //convert to english and click join us
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(
                HLoc.langicon1)).click();
        HLoc.LangIcon2();
        HLoc.LangIcon3();

        //click join us as a participant
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(HLoc.joinus)).click();

        //enter name and username
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(RegLoc.text));
        RegLoc.Name("shima");
        RegLoc.User_Name("shimaezz29");
        //choose country
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.countryinput
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.option)).click();

        // choose gender
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.genderinput
        )).click();
        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.gender
        )).click();

        //choose Government
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.goverinput
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                RegLoc.gover
        )).click();

        //Enter Existing email
        RegLoc.Email("shimaezz29@gmail.com");
        // Enter Phone Number
        RegLoc.Phone_Num("01156407138");
        //Enter Password
        RegLoc.Password("1234");
        //Re-Enter Password
        RegLoc.ReEnter_Password("1234");
        //CheckBox
        RegLoc.ChecjBox();
        //click create
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        Actions actions = new Actions(driver);
        actions.moveToElement(RegLoc.Create_Btn()).click().perform();

        //Assertion
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.presenceOfElementLocated(RegLoc.assert1));
        RegLoc.ValidAssertReg();


    }

    @AfterMethod(enabled = false)
    void close() {
        driver.quit();
    }
}


