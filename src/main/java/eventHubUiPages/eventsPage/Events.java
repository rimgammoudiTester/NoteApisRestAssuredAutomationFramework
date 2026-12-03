package eventHubUiPages.eventsPage;/*package eventHubUiPages.eventsPage;

import enums.eventSearch.EventSearch;
import eventHubUiPages.addEventsPage.AddEvents;
import genericUiKeywords.GenericUiKeyWords;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.Map;

import static utility.constants.uiConstants.eventsPageConstants.EventPageConstants.*;


public class Events extends GenericUiKeyWords {


    private static final Log log = LogFactory.getLog(Events.class);
    AddEvents addEvents;

    public Events(WebDriver driver) {
        super(driver);
    }

    //Locators
    private final By searchBar = By.xpath("//input[@placeholder=\"Search events, venues…\"]");
    private final By categoryDropDown = By.xpath("(//div/select)[1]");
    private final By citiesDropDown = By.xpath("(//div/select)[2]");
    private final By addNewEventButton = By.xpath("//a/button");
    private final By bookNowButton = By.xpath("//div/a[text()=\"Book Now\"]");
    private final By clearFiltersButton = By.xpath("//div/button[text()=\"Clear filters\"]");
    private final String dropDownTagName = "option";


    /***/

    // search for event
   /* public void searchForEvent(Map<String, String> eventToSearch, EventSearch searchType) {
        switch (searchType) {
            case SEARCH_BY_KEYWORD -> {
                log.info("You're going to apply search with keywords");
                fillInWebElementAndPressEnter(searchBar, eventToSearch.get(EVENT_NAME_CONSTANT), "ENTER");


            }

            case SEARCH_BY_CITIES -> {
                log.info("You're going to apply search with cities");
                clickTheValueOfDropDown(citiesDropDown, eventToSearch.get(EVENT_CITIES_CONSTANT), dropDownTagName);


            }
            case SEARCH_BY_CATEGORY -> {
                log.info("You're going to apply search with category");
                clickTheValueOfDropDown(categoryDropDown, eventToSearch.get(EVENT_CATEGORY_CONSTANT), dropDownTagName);


            }

            case SEARCH_BY_BOTH_FILTERS -> {
                log.info("You're going to apply search with Both filters");
                clickTheValueOfDropDown(categoryDropDown, eventToSearch.get(EVENT_CATEGORY_CONSTANT), dropDownTagName);
                clickTheValueOfDropDown(citiesDropDown, eventToSearch.get(EVENT_CITIES_CONSTANT), dropDownTagName);


            }
            case SEARCH_BY_KEYWORD_AND_FILTERS -> {
                log.info("You're going to apply both search with keywords and the two filters");
                fillInWebElementAndPressEnter(searchBar, eventToSearch.get(EVENT_NAME_CONSTANT), "ENTER");
                clickTheValueOfDropDown(categoryDropDown, eventToSearch.get(EVENT_CATEGORY_CONSTANT), dropDownTagName);
                clickTheValueOfDropDown(citiesDropDown, eventToSearch.get(EVENT_CITIES_CONSTANT), dropDownTagName);


            }

            default -> {
                log.info("The search method you're given is completely wrong");
            }

        }
    }

    //Method usefully to clear filters

    public void clearFilter()
    {

        clickInElement(clearFiltersButton);
    }

    //Method usefull to add new Event

    public void accessToAddNewEvent()
    {

        clickInElement(addNewEventButton);
    }


    //Method useful to access to booking page

    public void accessToBooking()
    {
        clickInElement(bookNowButton);
    }


}*/
