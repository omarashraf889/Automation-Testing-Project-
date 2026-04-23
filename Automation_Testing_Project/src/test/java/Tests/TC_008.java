package Tests;

import Base.BaseTest;
import Page.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_008 extends BaseTest {

    HomePage HP;

    @Test
    public void verifyFacebookLink(){



        HP = new HomePage(driver);

        HP.scrollToFooter();
        HP.clickFacebook();
        HP.URLMSG("facebook.com");
    }
}
