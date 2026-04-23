package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;


public class SearchResultPage {

    WebDriver driver;
    WebDriverWait wait;

    public SearchResultPage(WebDriver d)
    {
        this.driver = d;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));

    }
    By  PageTitle = By.className("text-3xl");
    public void PageTitle()
    {
       String s =wait.until(ExpectedConditions.visibilityOfElementLocated(PageTitle)).getText();
       Assert.assertEquals(s, "كيف تنضم إلى البنك؟");
    }
}
