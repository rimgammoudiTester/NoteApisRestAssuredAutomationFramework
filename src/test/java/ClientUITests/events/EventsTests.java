package ClientUITests.events;/*package ClientUITests.events;

import bases.uiBase.UiBase;
import enums.eventSearch.EventSearch;
import eventHubUiPages.eventsPage.Events;
import org.assertj.core.api.Assertions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pojoClasses.eventSearchPojo.EventSearchPojo;

import java.util.HashMap;
import java.util.Map;

import static enums.eventSearch.EventSearch.*;
import static utility.constants.uiConstants.eventsPageConstants.EventPageConstants.EVENT_WEBSITE_CONSTANT;

public class EventsTests extends UiBase {

    /**
     * @Author Rim Gammoudi
     */
   /* Events events;
    EventSearchPojo eventSearchPojo;
    Map<String,String> mapOfSearchPojo;

    @DataProvider
    public static Object[][] getSearchType() {
        return new Object[][]{

                {SEARCH_BY_KEYWORD},
                {SEARCH_BY_CATEGORY},
                {SEARCH_BY_CITIES},
                {SEARCH_BY_BOTH_FILTERS},
                {SEARCH_BY_KEYWORD_AND_FILTERS},


        };
    }


    @BeforeClass
    public void intializeClasses() {
        events = new Events(driver);
        mapOfSearchPojo = new HashMap<>();

    }


    //Method useful to test if add new Event button access to add new Event page
    @Test(description = "check if add event button access to add event page ")
    public void checkIfAddEventButtonAccessToAddEventPage() {
        events.accessToAddNewEvent();
        Assertions.assertThat(driver.getCurrentUrl()).isEqualTo(EVENT_WEBSITE_CONSTANT);
        log.info("The add new Event Button is successfully accessing to add event page ");


    }

    //Method useful to test if booking now button access to booking now page
    @Test(description = "check if booking now  button access to booking now page ")
    public void checkIfBookingNowButtonAccessToBookingNowPage() {
        events.accessToBooking();
        Assertions.assertThat(driver.getCurrentUrl()).isEqualTo(EVENT_WEBSITE_CONSTANT);
        log.info("The booking now Button is successfully accessing to booking now page ");


    }




    /*Method useful to search for event with different methods  */

   /* @Test(description = "search the event with different methods either with keywords, by category , city or both of them", dataProvider = "getSearchType")
    public void searchforEventwithDiffrentMethods(EventSearch searchMethod) {

        switch (searchMethod) {
            case SEARCH_BY_KEYWORD -> {
                log.info("The search will be done be keyword");
                events.searchForEvent(mapOfSearchPojo, SEARCH_BY_KEYWORD);
                Assertions.assertThat(driver.getCurrentUrl()).isEqualTo(EVENT_WEBSITE_CONSTANT);
                log.info("The booking now Button is successfully accessing to booking now page ");

            }
            case SEARCH_BY_CATEGORY -> {
                log.info("The search will be done by category");
                events.searchForEvent(mapOfSearchPojo, SEARCH_BY_CATEGORY);
                Assertions.assertThat(driver.getCurrentUrl()).isEqualTo(EVENT_WEBSITE_CONSTANT);
                log.info("The booking now Button is successfully accessing to booking now page ");

            }
            case SEARCH_BY_CITIES -> {
                log.info("The search will be done by cities");
                events.searchForEvent(mapOfSearchPojo, SEARCH_BY_CITIES);
                Assertions.assertThat(driver.getCurrentUrl()).isEqualTo(EVENT_WEBSITE_CONSTANT);
                log.info("The booking now Button is successfully accessing to booking now page ");

            }
            case SEARCH_BY_BOTH_FILTERS -> {
                log.info("The search will be done by both filters");
                events.searchForEvent(mapOfSearchPojo, SEARCH_BY_BOTH_FILTERS);
                Assertions.assertThat(driver.getCurrentUrl()).isEqualTo(EVENT_WEBSITE_CONSTANT);
                log.info("The booking now Button is successfully accessing to booking now page ");

            }
            case SEARCH_BY_KEYWORD_AND_FILTERS -> {
                log.info("The search will be done by keyword and filters");
                events.searchForEvent(mapOfSearchPojo, SEARCH_BY_BOTH_FILTERS);
                Assertions.assertThat(driver.getCurrentUrl()).isEqualTo(EVENT_WEBSITE_CONSTANT);
                log.info("The booking now Button is successfully accessing to booking now page ");

            }
            case null, default -> {
                log.info("The search method is completely wrong !!");


            }

        }


    }


}*/
