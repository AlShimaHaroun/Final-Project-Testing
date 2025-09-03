package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePageLoc {
    WebDriver driver;
    public By langicon1 = By.cssSelector("svg[data-testid='LanguageIcon']");
    public  By langicon2 = By.xpath("//div[.=\"English\"]");
    public  By langicon3 = By.xpath("(//button[@class=\"btn btn-outline-primary mx-1 navbar_btn_signup__z4Cok\"])[1]");
    public  By joinus = By.linkText("Join us as a participant");
    public  By signinbtn = By.xpath("(//button[@class=\"btn btn-primary mx-1  navbar_btn_signin__aLCnP\"])[1]");

    public HomePageLoc(WebDriver D){
        this.driver = D;
    }

   public  void  LangIcon2(){
        driver.findElement(langicon2).click();
}

   public void  LangIcon3(){
        driver.findElement(langicon3).click();
    }
    public void Signin_Btn(){
        driver.findElement(signinbtn).click();
    }


}
