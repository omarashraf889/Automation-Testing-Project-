package Tests;

import Base.BaseTest;
import Page.HomePage;
import Page.LoginPage;
import Page.SignUpPage;
import org.testng.annotations.Test;

public class TC_005 extends BaseTest {


    HomePage HP;
    LoginPage LP;

    @Test
    public void openRegistrationPage(){

        HP = new HomePage(driver);
        LP = new LoginPage(driver);

        HP.LoginBut();
        LP.setlog("ashrafomar899@gmail.com","123456");
        LP.Click();
        LP.ErrorMsg();


    }
}
