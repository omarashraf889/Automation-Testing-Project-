package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;
    public HomePage(WebDriver d)
    {
        this.driver = d;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }


    By SideMenu = By.cssSelector("svg[stroke-linecap='round']");
    By Search = By.cssSelector("input[type='search']");
    By searchResult = By.className("border-border-default");
    By allCoursesBtn = By.xpath("//a[contains(text(),'عرض الدورات التدريبية')]");
    By registerBtn = By.xpath("//a[@href='/ar/auth/register']");
    By loginBtn = By.cssSelector("a[href*='/auth/login']");
    By facebookIcon = By.cssSelector("g[clip-path='url(#clip0_1484_106507)']");
    By linkedinIcon = By.xpath("//a[contains(@href,'linkedin.com')]");
    By youtubeIcon = By.xpath("//a[contains(@href,'youtube.com')]");


    public void SideMenuBut ()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(SideMenu)).click();
    }
    public void SearchBar ()
    {

        driver.findElement(Search).sendKeys("كيف تنضم إلى البنك" );

    }
    public void clickSearchResult() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchResult)).click();

    }
    public void openAllCourses ()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(allCoursesBtn)).click();
    }
    public void clickJoinUs(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(registerBtn)).click();

    }
    public void URL()
    {
        Assert.assertTrue(driver.getCurrentUrl().contains("/signup"));
    }

    public void LoginBut ()
    {

        wait.until(ExpectedConditions.visibilityOfElementLocated(loginBtn)).click();

    }
    public void scrollToFooter(){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }
    public void clickFacebook(){
        wait.until(ExpectedConditions.elementToBeClickable(facebookIcon)).click();
    }

    public void clickLinkedIn(){
        wait.until(ExpectedConditions.elementToBeClickable(linkedinIcon)).click();
    }

    public void clickYouTube(){
        wait.until(ExpectedConditions.elementToBeClickable(youtubeIcon)).click();
    }
    public void URLMSG(String MSG){
        Assert.assertTrue(driver.getCurrentUrl().contains(MSG));
    }

}
