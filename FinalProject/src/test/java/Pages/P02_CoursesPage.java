package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;


public class P02_CoursesPage {
    WebDriver driver;
    WebDriverWait wait;

    private By coursesloc = By.linkText("Courses");
    private By catriconloc = By.className("fa-cart-plus");
    private By freecoursesloc = By.id("Free");

   public P02_CoursesPage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enroll_to_paid_course(String index){
        driver.findElement(coursesloc).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement enrollbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@class=\"btn test2 d-flex justify-content-center align-items-center gap-1 btn-primary  \"])["+index+"]")));
        enrollbtn.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public void add_another_course_To_cart(String index){
        driver.findElement(catriconloc).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement enrollbtn2 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@class=\"btn test2 d-flex justify-content-center align-items-center gap-1 btn-primary  \"])["+index+"]")));
        enrollbtn2.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    public void enroll_to_free_courses(int index){
        driver.findElement(coursesloc).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(freecoursesloc).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement enrollbtn3 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@class=\"btn test2 d-flex justify-content-center align-items-center gap-1 btn-success  \"])["+index+"]")));
        enrollbtn3.click();
    }
    public void remove_course(){
       driver.findElement(By.className("fa-trash-alt")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        Assert.assertTrue(driver.findElement(By.className("card-title")).getText().equals("Your basket is empty."));
    }
}
