package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;
import java.util.List;

public class P04_Course_BrowsingLoc {
    WebDriver driver;
    WebDriverWait wait;
    public By coursebtn = By.xpath("(//a[@href=\"/all-courses\"])[1]");
    public By price =By.xpath("(//label[@for=\"Paid\"])[1]");
    public By deliverymethod = By.xpath("(//label[@for=\"No_Pace\"])[1]");
    public By viewmore= By.xpath("(//span[@class=\"mb-2 text-primary\"])[1]");
    public By category = By.xpath("(//label[@for=\"programming_and_technology\"])[1]");
    public By assert1 = By.xpath("(//div[@class=\"MuiPaper-root MuiPaper-elevation MuiPaper-rounded MuiPaper-elevation1 MuiCard-root   course-card muiltr-s18byi\"])");
    public By firstcourse = By.xpath("(//div[@class=\"MuiCardMedia-root muiltr-1f3mm03\"])[1]");
    public By assert2 = By.xpath("(//h1[@class=\"courseDetails_courseTitle__tmIRd\"])[1]");

    public P04_Course_BrowsingLoc(WebDriver D){
        this.driver=D;
    }
    public void CourseBtn(){
        driver.findElement(coursebtn).click();
    }
    public void Price(){
        driver.findElement(price).click();
    }
    public void DeliveryMethod(){
        driver.findElement(deliverymethod).click();
    }
    public WebElement ViewMore(){
         return driver.findElement(viewmore);
    }
    public void Category(){
        driver.findElement(category).click();
    }
    public void ValidAsserton(){
        wait = new WebDriverWait(driver,Duration.ofSeconds(20));
        List<WebElement> courses = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(assert1));
        Assert.assertTrue(courses.size() > 0 , "No courses found");
    }

    public void FirstCourse(){
        driver.findElement(firstcourse).click();
    }
    public void ValidAsserton2(){
        wait =new WebDriverWait(driver,Duration.ofSeconds(10));
        boolean x = driver.findElement(assert2).isDisplayed();
        Assert.assertTrue(x, "Title Is Not Displayed");
    }
}
