package Tests;

import Base.BaseTest;
import Page.HomePage;
import Page.SignUpPage;
import org.testng.annotations.Test;

public class TC_004 extends BaseTest {

    HomePage HP;
    SignUpPage SUP;

    @Test
    public void openRegistrationPage(){



        HP = new HomePage(driver);
        SUP = new SignUpPage(driver);


        HP.clickJoinUs();
        SUP.Info("ashrafomar899@gmail.com","01044263246","123456","123456");
        SUP.DropDowen("Egypt","Giza","Male");
        SUP.Click();
        SUP.Msg();

    }




}
