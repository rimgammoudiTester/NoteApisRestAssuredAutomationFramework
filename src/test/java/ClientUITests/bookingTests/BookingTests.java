package ClientUITests.bookingTests;/*package ClientUITests.bookingTests;

import bases.uiBase.UiBase;
import enums.booking.cancelation.BookingCancelation;
import eventHubUiPages.bookingPage.Booking;
import org.assertj.core.api.Assertions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.HashMap;

import static enums.booking.cancelation.BookingCancelation.FROM_BOOKING_DETAILS_PAGE;
import static enums.booking.cancelation.BookingCancelation.FROM_BOOKING_LIST;
import static utility.constants.uiConstants.booking.constants.BookingConstants.*;
import static utility.constants.uiConstants.eventsPageConstants.EventPageConstants.EVENT_WEBSITE_CONSTANT;

public class BookingTests extends UiBase {

    /**
     * @Author Rim Gammoudi
     */

   /* Booking booking;

    @DataProvider
    public static Object[][] getThePageNameOfBookingCancellation() {
        return new Object[][]{

                {FROM_BOOKING_LIST},
                {FROM_BOOKING_DETAILS_PAGE}


        };
    }

    @BeforeClass
    public void intializenecessaryclassesforbookingpage() {
        booking = new Booking(driver);

    }

    @Test(description = "cancel the booking feature", dataProvider = "getThePageNameOfBookingCancellation")
    public void cancelTheBooking(BookingCancelation bookingCancelation) throws Exception {
        if (bookingCancelation.equals(FROM_BOOKING_LIST)) {
            booking.cancelBookingByItsName(BOOKING_TO_CANCEL, FROM_BOOKING_LIST);
            log.info("The booking  is already canceled");
            Assertions.assertThat(booking.verifyThatTheBookingEventIsRemovedFromList()).isTrue();
            log.info("The booking is already removed from booking's list");
        } else if (bookingCancelation.equals(FROM_BOOKING_DETAILS_PAGE)) {
            booking.cancelBookingByItsName(BOOKING_TO_CANCEL, FROM_BOOKING_DETAILS_PAGE);
            Assertions.assertThat("").isEqualTo(BOOKING_URL);
            log.info("The error message of removed booking is already displayed !");
            Assertions.assertThat(driver.getCurrentUrl()).isEqualTo(BOOKING_URL);
        }


    }


    @Test(description = " Test to verify that one click on the button view the details of booking redirect the user to the booking page ")
    public void accessToBookingDetailsPage() {
        booking.accessBookingDetailsPage();
        Assertions.assertThat(driver.getCurrentUrl()).isEqualTo(BOOKING_URL);
        log.info("you're in the booking details page url  !");


    }

    @Test(description = "extract the details of event")
    public void getTheDetailsOfEvent() {
        HashMap<String, Object> detailsOfEvent = booking.extractDetailsOfAnEvent(BOOKING_TO_EXTRACT);
        Assertions.assertThat(detailsOfEvent.get(DATE)).isEqualTo(DATE_VALUE);
        log.info("The date of event is same one as expected ");
        Assertions.assertThat(detailsOfEvent.get(TICKETS_NUMBERS)).isEqualTo(TICKETS_NUMBERS_VALUE);
        log.info("The ticket numbers of event is same one as expected ");
        Assertions.assertThat(detailsOfEvent.get(COUNTREY)).isEqualTo(COUNTREY_VALUE);
        log.info("The countrey of event is same one as expected ");
        Assertions.assertThat(detailsOfEvent.get(EVENT_BOOKED)).isEqualTo(EVENT_BOOKED_VALUE);
        log.info("The event booked is same one as expected ");
        Assertions.assertThat(detailsOfEvent.get(TOTAL_EVENT_BOOKED)).isEqualTo(TOTAL_EVENT_BOOKED_VALUE);
        log.info("The event's total booked is same one as expected ");
        Assertions.assertThat(detailsOfEvent.get(EVENT_BOOKED_STATUS)).isEqualTo(EVENT_BOOKED_STATUS_VALUE);
        log.info("The event's status booked is same one as expected ");
        Assertions.assertThat(detailsOfEvent.get(EVENT_BOOKED_REFERENCE)).isEqualTo(EVENT_BOOKED_REFERENCE_VALUE);
        log.info("The event's reference booked is same one as expected ");
        Assertions.assertThat(detailsOfEvent.get(EVENT_BOOKED_ID)).isEqualTo(EVENT_BOOKED_ID_VALUE);
        log.info("The event's Id booked is same one as expected ");


    }

    @Test(description = " verify the total of my booking list feature")
    public void verifyTheTotalOfMyBookingsList() {
        int totalOfBookingList;
        totalOfBookingList = booking.getTheTotalOfBookingElements();
        log.info("The total number of booking in the list is :{}", totalOfBookingList);
        Assertions.assertThat(totalOfBookingList).isEqualTo(TOTAL_BOOKING);
        log.info("The total number of booking in the list is the same as the expected one");


    }

    //Method usefully to browse events of booking
    @Test(description = "Browse the Events Of Booking")
    public void browseEventsOfBooking() {
        if (!booking.verifyThatBookingListIsEmpty()) {
            booking.clearAllBooking();

        }
        booking.browseEvents();
        Assertions.assertThat(driver.getCurrentUrl()).isEqualTo(EVENT_WEBSITE_CONSTANT);
        log.info("you're in the event's page");


    }

    //Method usefully to clear all booking
    @Test(description = "Clear all the booking feature")
    public void clearAllBookings() {
        booking.clearAllBooking();
        log.info("The booking list is Successfully cleared");
        Assertions.assertThat(booking.verifyThatBookingListIsEmpty()).isTrue();
        log.info("The booking list is empty after removing all booking events");

    }

}*/
