package eventHubUiPages.homeLinksPage;
import enums.eventAccessEnum.EventAccessFromDiffrentButton;
import genericUiKeywords.GenericUiKeyWords;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.function.Consumer;

import static enums.eventAccessEnum.EventAccessFromDiffrentButton.*;
import static utility.constants.uiConstants.eventHomePageLinksConstants.EventHomePageLinksConstants.*;

public class HomePage extends GenericUiKeyWords {

    /**
     * Author
     * Rim Gammoudi
     */
    HashMap<String, Consumer<String>> mapOfLinks = new LinkedHashMap<>();


    public HomePage(WebDriver driver) {
        super(driver);
        accessPageByLinkAction();
    }

    //Locators for login page
    private final By myBookingButton = By.xpath("//button[text()=\"My Bookings\"]");
    private final By browseEventsButton = By.xpath("Browse Events →");
    private final By exploreAllEventsButton = By.xpath("Explore All Events");
    private final By viewAllLinklocator = By.xpath("View all →");
    private final By homePageLocator = By.xpath("#nav-home");
    private final By eventsPageLocator = By.xpath("#nav-events");
    private final By logoutLocator = By.xpath("#logout-btn");
    private final By bookingLocator =By.xpath("#nav-bookings");
    private final By adminLocator = By.xpath("//div//button[text()=\"Admin\"]");
    private final By eventHubLogoLocator =By.xpath("//div//span[text()=\"EventHub\"]");


    /**
     * Missing locators
     **/


//Methods for


    //Method useful to  perform access page by it link
    public void accessPageByLinkAction() {
        mapOfLinks.put(HOME_PAGE_OF_EVENTHUB, (String) -> {
            clickInElement(homePageLocator);

        });
        mapOfLinks.put(EVENTS, (String) -> {
            clickInElement(eventsPageLocator);

        });
        mapOfLinks.put(MY_BOOKINGS, (String) -> {
            clickInElement(bookingLocator);

        });
        mapOfLinks.put(ADMIN, (String) -> {
            clickInElement(adminLocator);

        });

        mapOfLinks.put(EVENTHUB_LOGO, (String) -> {
            clickInElement(eventHubLogoLocator);

        });

    }

    //Method uesful to login
    public void accessToEventWebPage(String navbarWebPageName) throws Exception {
        if (!(navbarWebPageName.isEmpty() && mapOfLinks == null)) {
            mapOfLinks.get(navbarWebPageName).accept(navbarWebPageName);
        } else {
            throw new Exception("the navbarPage name can't be empty string and the mapsOfLink ahould contain au minimum one value");
        }

    }
    //Method uesful to explore events

    public void exploreEvents(EventAccessFromDiffrentButton eventButton) {

        if (eventButton != null) {
            if (eventButton.equals(BROWSE_EVENT)) {
                clickInElement(browseEventsButton);
            } else if (eventButton.equals(EXPLORE_ALL_EVENT)) {
                //scrollIntoWebElement(exploreAllEventsButton);
                clickInElement(exploreAllEventsButton);
            } else if (eventButton.equals(VIEW_ALL)) {
                clickInElement(viewAllLinklocator);
            }

        } else {
            throw new IllegalArgumentException("the vaule entreted don't correspond to any of button's text of event explore");
        }

    }

    //Method uesful to return the given information of the detail that need to be extract

    public void accessMyBookingsFromHomePage() {

    }


}
