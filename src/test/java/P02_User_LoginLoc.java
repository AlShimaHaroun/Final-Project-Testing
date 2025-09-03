package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import java.util.Set;

public class P02_User_LoginLoc {
    WebDriver driver;
    public  By username  = By.xpath("(//input[@id=\"username\"])[1]");
    public  By password = By.xpath("(//input[@id=\"password\"])[1]");
    public  By assert1 = By.xpath("(//img[@src=\"/static/media/FirstImage.3731f5add24f7f1fd533.webp\"])[1]");
    public  By googleaccbtn = By.xpath("(//button[@class=\"btn btn-light border signin_btn_signIn__Cvkrj\"])[1]");
    public  By assert2 = By.xpath("(//input[@class=\"whsOnd zHQkBf\"])[1]");
    private By signin = By.xpath("(//button[@class=\"btn btn-primary w-50 signup--btn\"])[1]");

    public P02_User_LoginLoc(WebDriver D){
        this.driver = D;
    }
    public  void  UserName(String S){
        driver.findElement(username).sendKeys(S);
    }
    public  void  Password(String P){
        driver.findElement(password).sendKeys(P);
    }
    public  void  SignIn(){
        driver.findElement(signin).click();
    }
    public  void ValidAssert(){
        boolean x = driver.findElement(assert1).isDisplayed();
        Assert.assertTrue(x);
    }
    public  void GoogleAccBtn(){
         driver.findElement(googleaccbtn).click();
    }

    public  void ValidAssert2(){
        boolean x = driver.findElement(assert2).isDisplayed();
        Assert.assertTrue(x,"Not Displayed!");
    }
    public  void Switch(){
        String originalwindow = driver.getWindowHandle();
        Set<String> allwindows = driver.getWindowHandles();
        for (String newwindow: allwindows){
            if (!newwindow.equals(originalwindow)){
                driver.switchTo().window(newwindow);
                break;
                 }
              }
    }
}
