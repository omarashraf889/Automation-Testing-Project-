package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;
    public LoginPage(WebDriver d)
    {
        this.driver = d;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }

    By Mail = By.id("email");
    By Pass = By.id("password");
    By loginError = By.xpath("//p[text()='لم يتم العثور على حساب نشط للبيانات المقدمة']");
    By loginSubmitBtn = By.xpath("//button[@type='submit' and text()='تسجيل الدخول']");
    By emailError = By.xpath("//p[text()='البريد الإلكتروني مطلوب']");
    By passwordError = By.xpath("//p[text()='كلمة المرور مطلوبة']");

    public void setlog(String M,String P) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(Mail)).sendKeys(M);
        driver.findElement(Pass).sendKeys(P);
    }
    public void Click()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginSubmitBtn)).click();
    }
    public void ErrorMsg()
    {
        String s =wait.until(ExpectedConditions.visibilityOfElementLocated(loginError)).getText();
        Assert.assertEquals(s, "لم يتم العثور على حساب نشط للبيانات المقدمة");
    }
    public void ErrorMsg1()
    {
        String s =wait.until(ExpectedConditions.visibilityOfElementLocated(emailError)).getText();
        Assert.assertEquals(s, "البريد الإلكتروني مطلوب");
    }
    public void ErrorMsg2()
    {
        String s =wait.until(ExpectedConditions.visibilityOfElementLocated(passwordError)).getText();
        Assert.assertEquals(s, "كلمة المرور مطلوبة");
    }

}
