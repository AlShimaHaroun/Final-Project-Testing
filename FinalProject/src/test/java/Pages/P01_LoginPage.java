package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class P01_LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    private By languagedropdown = By.xpath("//div[@class=\" muirtl-wvevft-control\"]");
    private By englishoption = By.xpath("//*[.='English']");
    private By signinlink = By.className("navbar_btn_signin__aLCnP");
    private By usernameloc = By.xpath("//input[@name=\"username\"]");
    private By passwordloc = By.xpath("//input[@id=\"password\"]");
    private By signinbtn = By.className("signup--btn");


   public P01_LoginPage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public void convert_to_english(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("navbar_btn_signin__aLCnP")));

        WebElement langSwitcher = wait.until(ExpectedConditions.elementToBeClickable(languagedropdown));
        langSwitcher.click();
        WebElement englishOption = wait.until(ExpectedConditions.elementToBeClickable(englishoption));
        englishOption.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


    }
    public void login(){

        driver.findElement(signinlink).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(usernameloc).sendKeys("fatmatarekk6");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.findElement(passwordloc).sendKeys("Zg_n6gnAs92X62N");
        driver.findElement(signinbtn).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        Assert.assertTrue(driver.findElement(By.className("navbar_shoppingCart__Jr8Pn")).isDisplayed());
    }
}
