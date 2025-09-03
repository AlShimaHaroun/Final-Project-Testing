package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;


public class P01_User_RegisterLoc {
    WebDriver driver;
    public  By text = By.xpath("(//h1[@class=\"text-center\"])[1]");
    private By name = By.id("name");
    private By username = By.id("username");
    public  By countryinput = By.xpath("(//div[@class=\"MuiSelect-select MuiSelect-outlined MuiInputBase-input MuiOutlinedInput-input MuiInputBase-inputSizeSmall muiltr-182didf\"])[1]");
    public  By option = By.xpath("//li[contains(text(),'Egypt')]");
    public  By genderinput = By.xpath("(//small[@class=\"text-muted\"])[1]");
    public  By gender = By.xpath("//li[contains(text(),'Female')]");
    public  By goverinput = By.xpath("(//div[@id=\"government-select\"])[1]");
    public  By gover = By.xpath("//li[contains(text(),'Aswan')]");
    private By email = By.xpath("(//input[@id=\"email\"])[1]");
    private By phonenum = By.xpath("(//input[@id=\"phone_number\"])[1]");
    private By password = By.xpath("(//input[@id=\"password\"])[1]");
    private By reenterpassword = By.xpath("(//input[@id=\"confirmPassword\"])[1]");
    private By checkbox = By.xpath("(//input[@class=\"PrivateSwitchBase-input muiltr-1m9pwf3\"])[1]");
    public  By createbtn = By.xpath("(//button[@class=\"btn btn-primary w-50 mt-2 signup--btn\"])[1]");
    public  By assert1 = By.cssSelector("img[src=\"/static/media/FirstImage.3731f5add24f7f1fd533.webp\"]");
    public  By googleacc = By.xpath("(//button[@class=\"btn btn-light border signup_btn_signUp__Gj-kN\"])[1]");
    public  By assert2 = By.linkText("Sign in");
    public P01_User_RegisterLoc(WebDriver D) {
        this.driver = D;
    }

    public void Name(String S1) {
        driver.findElement(name).sendKeys(S1);
    }

    public void User_Name(String S2) {
        driver.findElement(username).sendKeys(S2);
    }

    public void Email(String e) {
        driver.findElement(email).sendKeys(e);
    }

    public void Phone_Num(String ph) {
        driver.findElement(phonenum).sendKeys(ph);
    }

    public void Password(String p) {
        driver.findElement(password).sendKeys(p);
    }

    public void ReEnter_Password(String p) {
        driver.findElement(reenterpassword).sendKeys(p);
    }

    public void ChecjBox() {
        driver.findElement(checkbox).click();
    }

    public WebElement Create_Btn() {
        return driver.findElement(createbtn);
    }

    public void ValidAssertReg() {
        boolean y = driver.findElement(assert1).isDisplayed();
        Assert.assertTrue(y);
    }
    public  void  ValidAssertGoogleAcc(){
        boolean x = driver.findElement(assert2).isDisplayed();
        Assert.assertTrue(x);
    }

}
