package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;


public class P05_Course_EnrollementLoc {
    WebDriver driver;
    WebDriverWait wait;
    public By freepricebtn = By.xpath("(//label[@for=\"Free\"])");
    public By enrollbtn = By.xpath("(//button[@class=\"btn test2 d-flex justify-content-center align-items-center gap-1 btn-primary  \"])[1]");
    public By paidprice = By.xpath("(//label[@for=\"Paid\"])");
    public By assert1 = By.xpath("(//img[@src=\"/static/media/FirstImage.3731f5add24f7f1fd533.webp\"])[1]");
    public By userbtn = By.xpath("(//p[@class=\"p-0 m-0\"])");
    public By mycoursebtn = By.xpath("(//a[@href=\"/Mycourses\"])");
    public By assert2 = By.xpath("(//h2[@class=\"coursename-mycourses\"])");
    public P05_Course_EnrollementLoc(WebDriver D){

        this.driver = D;
    }
    public void  FreePriceBtn(){
        driver.findElement(freepricebtn).click();
    }
    public WebElement EnrollBtn(){
        return driver.findElement(enrollbtn);
    }
    public void ValidateAssertion(){
        wait= new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean homepage = driver.findElement(assert1).isDisplayed();
        Assert.assertTrue(homepage);
    }
    public void  PaidPriceBtn(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.findElement(paidprice).click();
    }
    public void ValidateAssrtionURL(){
        String CurrentURL = driver.getCurrentUrl();
        Assert.assertTrue(CurrentURL.contains("payment"));
    }
    public void UserNameBtn(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.findElement(userbtn).click();
    }
    public void MyCourseBtn(){
       driver.findElement(mycoursebtn).click();
    }
    public void ValidateAssertcourse(){
        wait= new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean x = driver.findElement(assert2).isDisplayed();
        Assert.assertTrue(x);
    }
}
