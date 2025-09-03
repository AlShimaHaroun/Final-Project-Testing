package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class P03_Password_ResetLoc {
    WebDriver driver;
    WebDriverWait wait;
    public  By forgetpass = By.xpath("(//span[@class=\"text-primary forget text-end mt-1\"])[1]");
    public  By email = By.xpath("(//input[@id=\"email\"])[1]");
    private By getpassbtn = By.xpath("(//button[@class=\"btn btn-primary border\"])[1]");
    public  By assert1  = By.xpath("//*[contains(text(),'You will get an email to change the password soon')]");
    public  By username = By.xpath("(//input[@id=\"username\"])[1]");
    public  By newpass = By.xpath("(//input[@id=\"password\"])[1]");
    private By signinbtn = By.xpath("(//button[@class=\"btn btn-primary w-50 signup--btn\"])[1]");
    public  By assert2 = By.xpath("(//img[@src=\"/static/media/FirstImage.3731f5add24f7f1fd533.webp\"])[1]");
    public P03_Password_ResetLoc(WebDriver D){
        this.driver=D;
    }
    public void Forget_Pass(){
        driver.findElement(forgetpass).click();
    }
    public void Email(String e){
        driver.findElement(email).sendKeys(e);
    }
    public void UserName(String u){
       driver.findElement(username).sendKeys(u);
    }
    public void GetPassBtn(){
        driver.findElement(getpassbtn).click();
    }
    public void ValidAssert(){
        boolean x = driver.findElement(assert1).isDisplayed();
        Assert.assertTrue(x);
    }
    public void NewPass(String p){
        driver.findElement(newpass).sendKeys(p);
    }
    public void SignINBtn(){
        driver.findElement(signinbtn).click();
    }
    public void ValidAssert2(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean x = driver.findElement(assert2).isDisplayed();
        Assert.assertTrue(x,"Not Displayed Homa Page");
    }
}
