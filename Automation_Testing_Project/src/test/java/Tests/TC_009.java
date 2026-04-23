package Tests;

import Base.BaseTest;
import Page.HomePage;
import org.testng.annotations.Test;

public class TC_009 extends BaseTest {

    HomePage HP;

    @Test
    public void verifyLinkedInLink(){



        HP = new HomePage(driver);

        HP.scrollToFooter();
        HP.clickLinkedIn();
        HP.URLMSG("linkedin.com");
    }
}
