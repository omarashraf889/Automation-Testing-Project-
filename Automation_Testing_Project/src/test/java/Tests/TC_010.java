package Tests;

import Base.BaseTest;
import Page.HomePage;
import org.testng.annotations.Test;

public class TC_010 extends BaseTest {

    HomePage HP;

    @Test
    public void verifyYouTubeLink(){



        HP = new HomePage(driver);

        HP.scrollToFooter();
        HP.clickYouTube();
        HP.URLMSG("youtube.com");
    }
}
