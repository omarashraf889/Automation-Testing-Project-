package Tests;

import Base.BaseTest;
import Page.HomePage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_003 extends BaseTest {

    HomePage HP;

    @Test
    public void openRegistrationPage(){



        HP = new HomePage(driver);

        HP.clickJoinUs();
        HP.URL();


    }
}
