package Tests;

import Base.BaseTest;
import Page.HomePage;
import Page.LoginPage;
import org.testng.annotations.Test;

public class TC_006 extends BaseTest {
    HomePage HP;
    LoginPage LP;

    @Test
    public void openRegistrationPage(){

        HP = new HomePage(driver);
        LP = new LoginPage(driver);

        HP.LoginBut();
        LP.Click();
        LP.ErrorMsg1();
        LP.ErrorMsg2();



    }
}
