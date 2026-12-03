package ClientUITests.bookingTests;/*package ClientUITests.bookingTests;
import bases.uiBase.UiBase;
import enums.bookingDetailsBlocEnums.BookingDetailsBlocEnums;
import enums.cancelConfirmationEnum.CancelConfirmationEnum;
import eventHubUiPages.authentificationPages.Authentifications;
import eventHubUiPages.bookingPage.Booking;
import eventHubUiPages.bookingPage.BookingDetailsPage;
import org.assertj.core.api.Assertions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static enums.bookingDetailsBlocEnums.BookingDetailsBlocEnums.*;
import static enums.cancelConfirmationEnum.CancelConfirmationEnum.CANCEL;
import static enums.cancelConfirmationEnum.CancelConfirmationEnum.YES_CANCEL;
import static utility.constants.uiConstants.bookingDetailsPageConstants.BookingDetailsPageConstants.*;
import static utility.constants.uiConstants.loginConstants.USER_EMAIL;
import static utility.constants.uiConstants.loginConstants.USER_PASSWORD;

public class BookingDetailsPageTests extends UiBase {
    /**
     * @Author Rim Gammoudi
     */
   /* BookingDetailsPage bookingDetailsPage;
    Booking bookingPage;
    Authentifications loginPage;

    @DataProvider
    public static Object[][] getTheAnswerOfCancelConfirmationPopup() {
        return new Object[][]{

                {YES_CANCEL},
                {CANCEL}
        };
    }

    @BeforeClass
    public void intializeUsefulClassesForBooking() {
        loginPage = new Authentifications(driver);
        bookingPage = new Booking(driver);
        bookingDetailsPage = new BookingDetailsPage(driver);
        loginPage.login(USER_EMAIL, USER_PASSWORD);

    }

    @DataProvider
    public static Object[][] getTheNameOfBlocAndBookingDetailNameField() {
        return new Object[][]{
                /**Bloc one : Event Details  with all its  fields**/

             /*   {EVENT_DETAILS, EVENT},
                {EVENT_DETAILS, CATEGORY},
                {EVENT_DETAILS, DATE},
                {EVENT_DETAILS, VENUE},
                {EVENT_DETAILS, CITY},
                /**Bloc two : Customer Details  with all its  fields**/

              /*  {CUSTOMER_DETAILS, NAME},
                {CUSTOMER_DETAILS, EMAIL},
                {CUSTOMER_DETAILS, PHONE},

                /**Bloc three : Payment Summary  **/

             /*   {PAYMENT_SUMMARY, TICKETS},
                {PAYMENT_SUMMARY, PRICE_PER_TICKET},
                {PAYMENT_SUMMARY, TOTAL_PAID},

                /**  Bloc four Booking Information **/

              /*  {BOOKING_INFORMATION, BOOKED_ON},
                {BOOKING_INFORMATION, BOOKING_ID},

        };
    }

    //Method useful to cancel the booking from booking details page
    @Test(description = "cancel the booking feature from bookings details page", dataProvider = "getTheAnswerOfCancelConfirmationPopup")
    public void cancelTheBookingFromBookingsDetailsPage(CancelConfirmationEnum confirmationAnswer) {
        bookingDetailsPage.cancelbooking(confirmationAnswer);
        if (confirmationAnswer.equals(YES_CANCEL)) {
            //Assertion in case the answer is yes ( confirm cancel booking)
            Assertions.assertThat();

        } else if (confirmationAnswer.equals(CANCEL)) {
            //Assertion in case the answer is no ( don't cancel booking)
            Assertions.assertThat();
        }


    }

    //Method useful to back to  the booking  page
    @Test(description = "back to my bookings page")
    public void backToTheBookingPage() {
        bookingDetailsPage.backToMyBookings();
        Assertions.assertThat(driver.getCurrentUrl()).isEqualTo("booking page still to develop");


    }

    //Method useful to check the eligibility Of booking refund
    @Test(description = "check The eglibility for a booking's refund")
    public void checkTheEglibilityForBookingRefund() {
        Boolean isRefundEligible = true;
        isRefundEligible = bookingDetailsPage.checkTheRefundEligibility();
        Assertions.assertThat(isRefundEligible);

    }

    //Method useful to get the information of booking detail by given the bloc name and the information name
    @Test(description = "get the information of booking detail by given the bloc name and the information name", dataProvider = "getTheNameOfBlocAndBookingDetailNameField")
    public void getTheInformationOfBookingDetailsByBloc(BookingDetailsBlocEnums blocName, String fieldName) {
        String valueOfFieldDetail;

        valueOfFieldDetail = bookingDetailsPage.extractBookingByDetail(blocName, fieldName);
        //Double  assertion one from the ui the other from the api itself extract the value directly from the api
        //Ui assertion with the expected value
        Assertions.assertThat(valueOfFieldDetail).isEqualTo("expected value......still to develop  ");
        //extract the value from the api
        Assertions.assertThat(valueOfFieldDetail).isEqualTo("expected value. extracted api ....still to develop  ");
    }

    //Method useful to get the information of booking detail all in once
    @Test(description = "get the information of booking detail all ")
    public void getTheInformationOfBookingDetailsAllInOnce() {
        String valueOfFieldDetail;
        valueOfFieldDetail = bookingDetailsPage.extractBookingByDetail(blocName, fieldName);
        //Double  assertion one from the ui the other from the api itself extract the values directly from the api
        //Ui assertion with the expected values
        Assertions.assertThat(valueOfFieldDetail).isEqualTo("expected value......still to develop  ");
        //extract the values from the api
        Assertions.assertThat(valueOfFieldDetail).isEqualTo("expected value. extracted api ....still to develop  ");
    }


}*/
