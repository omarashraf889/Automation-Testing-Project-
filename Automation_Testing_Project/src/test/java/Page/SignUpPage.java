package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class SignUpPage {

    WebDriver driver;
    WebDriverWait wait;
    public SignUpPage(WebDriver d)
    {
        this.driver = d;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }
    By LocName = By.id("name");
    By LocMail = By.id("email");
    By LocNum = By.id("phone");
    By Locpass = By.id("password");
    By LocCpass = By.id("confirm_password");
    By LocC = By.cssSelector("button[aria-controls='radix-_r_12v_']");
    By LocO = By.cssSelector("button[aria-controls='radix-_r_130_']");
    By LocG = By.cssSelector("select[aria-hidden='true']");
    By LocM = By.cssSelector("option[value='Male']");
    By But = By.cssSelector("button[type=\"submit\"]");
    By usernameError = By.xpath("//p[text()='الاسم مطلوب']");

    public void Info (String Mail,String Num,String Pass,String Cpass )
    {

        wait.until(ExpectedConditions.visibilityOfElementLocated(LocMail)).sendKeys(Mail);


        driver.findElement(LocNum).sendKeys(Num);

        driver.findElement(Locpass).sendKeys(Pass);
        driver.findElement(LocCpass).sendKeys(Cpass);

    }
    public void DropDowen(String C,String O,String G)
    {
        WebElement x = driver.findElement(LocO);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value=arguments[1]", x, C);
        js.executeScript("arguments[0].dispatchEvent(new Event('change', { bubbles: true }))", x);

        WebElement y = driver.findElement(LocM);
        JavascriptExecutor jss = (JavascriptExecutor) driver;
        jss.executeScript("arguments[0].value=arguments[1]", y, O);
        jss.executeScript("arguments[0].dispatchEvent(new Event('change', { bubbles: true }))", y);

        WebElement z = driver.findElement(LocG);
        JavascriptExecutor jsss = (JavascriptExecutor) driver;
        jsss.executeScript("arguments[0].value=arguments[1]", z, G);
        jsss.executeScript("arguments[0].dispatchEvent(new Event('change', { bubbles: true }))", z);


    }
    public void Click ( )
    {

       driver.findElement(But).click();
    }
    public void Msg ( )
    {
        String s =wait.until(ExpectedConditions.visibilityOfElementLocated(usernameError)).getText();
        Assert.assertEquals(s, "الاسم مطلوب");
    }

}
