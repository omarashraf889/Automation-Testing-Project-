package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class CourseDetailsPage {


    WebDriver driver;
    WebDriverWait wait;
    public CourseDetailsPage(WebDriver d)
    {
        this.driver = d;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }

    By courseContentTitle = By.xpath("//h3[text()='محتوى الدورة']");
    By course = By.xpath("//h3[text()='نظرة عامة']");
    public void CourseDetails ()
    {
        String s =wait.until(ExpectedConditions.visibilityOfElementLocated(course)).getText();
        Assert.assertEquals(s, "نظرة عامة");
    }
    public void CourseSection()
    {
        String s =wait.until(ExpectedConditions.visibilityOfElementLocated(courseContentTitle)).getText();
        Assert.assertEquals(s, "محتوى الدورة");
    }

}
