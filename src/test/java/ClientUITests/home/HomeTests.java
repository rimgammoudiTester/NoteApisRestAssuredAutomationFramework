package ClientUITests.home;/*package ClientUITests.home;

import bases.uiBase.UiBase;
import enums.eventAccessEnum.EventAccessFromDiffrentButton;
import eventHubUiPages.authentificationPages.Authentifications;
import eventHubUiPages.homeLinksPage.HomePage;
import org.assertj.core.api.Assertions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static enums.eventAccessEnum.EventAccessFromDiffrentButton.*;
import static utility.constants.uiConstants.eventHomePageLinksConstants.EventHomePageLinksConstants.*;
import static utility.constants.uiConstants.loginConstants.USER_EMAIL;
import static utility.constants.uiConstants.loginConstants.USER_PASSWORD;

public class HomeTests extends UiBase {

    /**
     * @Author Rim Gammoudi
     */
  /*  Authentifications login;
    HomePage homePage;

    @DataProvider
    public  Object[][] accessEventPageByHomeEventPageButton() {
        return new Object[][]{
                {EXPLORE_ALL_EVENT},
                {BROWSE_EVENT},
                {VIEW_ALL}

        };
    }


    //Method useful to initialize the base classes needed for executing the homePage Tests
    @BeforeClass()
    public void initializeBaseClasses() {
        login = new Authentifications(driver);
        homePage = new HomePage(driver);
        login.login(getPropertyFromConfigFile(USER_EMAIL),getPropertyFromConfigFile(USER_PASSWORD));
    }

    @DataProvider
    public Object[][] getPageLinksOfEventHub() {

        return new Object[][]
                {
                        {HOME_PAGE_OF_EVENTHUB, HOME_PAGE_URL},
                        {EVENTS, EVENTS_PAGE_URL},
                        {MY_BOOKINGS, BOOKING_PAGE_URL},
                        // {ADMIN,},


                };
    }

    //Method useful to access web Pages
    @Test(dataProvider = "getPageLinksOfEventHub", description = "method to check that every web page access to the exact url")
    public void accessEventWebPages(String webPageName, String homePageUrl) throws Exception {
        homePage.accessToEventWebPage(webPageName);
        Assertions.assertThat(driver.getCurrentUrl()).isEqualTo(homePageUrl);
        log.info("the actual web page Url is successfully same to the expected web page url {}", homePageUrl);
    }

    //Method useful to accessTheEventSectionByEventButton

    @Test(description = "access to event section by home page event button", dataProvider = "accessEventPageByHomeEventPageButton")
    public void accessToEventPageByHomePageEventButton(EventAccessFromDiffrentButton eventButton)  {
        homePage.exploreEvents(eventButton);
        Assertions.assertThat(driver.getCurrentUrl()).isEqualTo(EVENTS_PAGE_URL);
        log.info("the actual web page Url is successfully same to the expected web page url " + EVENTS_PAGE_URL);
    }


}*/
