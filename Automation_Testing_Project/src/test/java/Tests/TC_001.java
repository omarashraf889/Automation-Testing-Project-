package Tests;

import Base.BaseTest;
import Page.HomePage;
import Page.SearchResultPage;
import org.testng.annotations.Test;

public class TC_001 extends BaseTest {

    HomePage HP;
    SearchResultPage SRP;
    @Test
    void RegisterTC() {
        HP = new HomePage(driver);
        SRP = new SearchResultPage(driver);

        HP.SideMenuBut();
        HP.SearchBar();
        HP.clickSearchResult();
        SRP.PageTitle();



    }

}