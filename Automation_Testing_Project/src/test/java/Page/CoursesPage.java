package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class CoursesPage {


    WebDriver driver;
    WebDriverWait wait;
    public CoursesPage(WebDriver d)
    {
        this.driver = d;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }

    By Course = By.cssSelector("img[loading='lazy']");
    By courseImage = By.xpath("//img[contains(@alt,'Power BI')]");
    By courseTitle = By.xpath("//h3[contains(text(),'Power BI')]");
    By instructorName = By.xpath("//h6[text()='مع محمود سراج']");
    By subscribeBtn = By.xpath("//button[contains(text(),'اشترك الآن')]");

    public void Course()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(Course)).click();
    }

    public void verifyImageIsDisplayed() {
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(courseImage)).isDisplayed());
    }
    public void VerifyCourseTitleIsDisplayed()
    {
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(courseTitle)).isDisplayed());
    }
    public void VerifyInstructorNameIsDisplayed()
    {
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(instructorName)).isDisplayed());
    }
    public void VerifySubscribeButtonIsDisplayed()
    {
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(subscribeBtn)).isDisplayed());
    }

}



