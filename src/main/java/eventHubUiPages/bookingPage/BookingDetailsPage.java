package eventHubUiPages.bookingPage;

import enums.cancelConfirmationEnum.CancelConfirmationEnum;
import genericUiKeywords.GenericUiKeyWords;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;

/*public class BookingDetailsPage extends GenericUiKeyWords {

    /**
     * Author
     * Rim Gammoudi
     *
     */

    /*Booking booking;

    @BeforeClass
    public void intializeBookingClass() {
        booking = new Booking(driver);

    }


    public BookingDetailsPage(WebDriver driver) {
        super(driver);
    }

    //Locators for booking details
    private final By backToBookingList = By.xpath("//button[text()=\"← Back to My Bookings\"]");
    private final By checkRefund = By.xpath("#check-refund-btn");
    private final By eligibilityLocator =By.xpath("//span/strong");
    private final By declineCancelationFromConfirmationPopup = By.xpath("//button[text()='Cancel']");
    private final By confirmCancelationFromConfirmationPopup = By.xpath("#confirm-dialog-yes");


    //button[text()="Cancel"]

    //Method useful to checkup the current url


    //Method useful to cancel the booking
    public void cancelbooking(CancelConfirmationEnum confirmationAnswer) {

        clickInElement(booking.getCancelButtonLocator());
        switch (confirmationAnswer) {
            case CANCEL -> {
                clickInElement(declineCancelationFromConfirmationPopup);
            }
            case YES_CANCEL -> {
                clickInElement(confirmCancelationFromConfirmationPopup);
            }

            default ->
                    throw new IllegalArgumentException("the value that you alreday given doesn't belong to any button of cancel confirmation popup");


        }


        //Method useful to check the status of confirm cancellation popup


    }

    //  method useful to get the url of specific booking Id
    public boolean returnTheSpecificUrlForBookingNameDetail(int bookingId) {
        boolean isTrue = false;
        if (driver.getCurrentUrl().equalsIgnoreCase("https://eventhub.rahulshettyacademy.com/bookings/" + bookingId)) {

            isTrue = true;


        }

        return isTrue;

    }

    //Method useful to extract The sucess message of cancel Booking Event
    public String getTheSuccessMessageOfCancelBooking()
    {


        return extractTextContentOfInput();
    }


        public boolean checkTheStatusOfConfirmCancellationPopup (CancelConfirmationEnum confirmationAnswer,int bookingID)
        {

            switch (confirmationAnswer) {
                case CANCEL -> {
                   return returnTheSpecificUrlForBookingNameDetail(bookingID);
                }
                case YES_CANCEL -> {
                  return;
                }

                default -> {
                    return false;

                }
            }


            //return true;
        }


        //method useful to back to booking list
        public void backToMyBookings () {
            clickInElement(backToBookingList);

        }

        //Method useful to check  refund's eligibility
        public void checkTheRefundEligibility () {


        }

        //Method useful to extract the booking details
        public void extractBookingByDetail () {


        }


    }*/
