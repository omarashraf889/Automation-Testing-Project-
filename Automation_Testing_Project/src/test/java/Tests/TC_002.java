package Tests;

import Base.BaseTest;
import Page.CourseDetailsPage;
import Page.CoursesPage;
import Page.HomePage;
import Page.SearchResultPage;
import org.testng.annotations.Test;

public class TC_002 extends BaseTest {
    HomePage HP;
    CoursesPage CP;
    CourseDetailsPage CDP;


    @Test
    void RegisterTC() {
        HP = new HomePage(driver);
        CP = new CoursesPage(driver);
        CDP = new CourseDetailsPage(driver);

        HP.openAllCourses();
        CP.Course();
        CDP.CourseDetails();
        CDP.CourseSection();




    }
}
