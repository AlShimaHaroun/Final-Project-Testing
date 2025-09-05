package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class P03_CheckoutPage {
    WebDriver driver;
    WebDriverWait wait;
    SoftAssert soft = new SoftAssert();

    private By carttextloc = By.className("cartText");
    private By cartcontentloc = By.className("cardContent");
    private By countercontloc = By.className("counterContainer");
    private By checoutbtn = By.className("process-btn");
    private By labelloc = By.id("staticBackdropLabel");
    private By visabtnloc = By.xpath("(//input[@class=\"form-check-input\"])[2]");
    private By proceedbtnloc = By.className("btn-warning"); //By.xpath("//button[@type=\"submit\"]");
    private By cardnumloc = By.id("cardNumber");
    private By cardnameloc = By.id("name");
    private By expmloc = By.id("cardExpiryMonth");
    private By expyloc = By.id("cardExpiryYear");
    private By cvv = By.id("cvv");
    private By contbtn = By.className("btn-primary");

    public P03_CheckoutPage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void course_added_to_cart(boolean expected){
        soft.assertEquals(driver.findElement(carttextloc).isDisplayed(),expected);
        soft.assertEquals(driver.findElement(cartcontentloc).isDisplayed(),expected);
        soft.assertAll();
    }

    public void check_counter_container(String value){

        soft.assertTrue(driver.findElement(countercontloc).getText().equals(value));
        soft.assertAll();
    }

    public void payment_methods_popUp_window(){
        driver.findElement(checoutbtn).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        Assert.assertTrue(driver.findElement(labelloc).isDisplayed());
    }

    public void card_information_form(){
        WebElement radiobtn = wait.until(ExpectedConditions.elementToBeClickable(visabtnloc));
        radiobtn.click();

        driver.findElement(proceedbtnloc).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(cardnumloc).sendKeys("8765 4323 4567 8765");
        driver.findElement(cardnameloc).sendKeys("fatma tarek hussien");
        driver.findElement(expmloc).sendKeys("08");
        driver.findElement(expyloc).sendKeys("26");
        driver.findElement(cvv).sendKeys("000");
        driver.findElement(contbtn).click();

        Assert.assertTrue(driver.findElement(By.xpath("//div[@class=\"text-danger text-center mb-2\"]")).isDisplayed());
    }
}
