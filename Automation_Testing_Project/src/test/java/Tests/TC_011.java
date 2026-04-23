package Tests;

import Base.BaseTest;
import Page.CoursesPage;
import Page.HomePage;
import org.testng.annotations.Test;

public class TC_011 extends BaseTest {
    HomePage HP;
    CoursesPage CP;
    @Test
    public void  VerifyCourseCardsUI(){



        HP = new HomePage(driver);
        CP = new CoursesPage(driver);

        HP.openAllCourses();
        CP.verifyImageIsDisplayed();
        CP.VerifyCourseTitleIsDisplayed();
        CP.VerifyInstructorNameIsDisplayed();
        CP.VerifySubscribeButtonIsDisplayed();

    }
}
