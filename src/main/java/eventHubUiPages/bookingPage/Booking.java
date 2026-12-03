package eventHubUiPages.bookingPage;/*package eventHubUiPages.bookingPage;
import enums.booking.cancelation.BookingCancelation;
import genericUiKeywords.GenericUiKeyWords;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pojoClasses.bookingPojo.BookingPojo;

import java.util.HashMap;

import static enums.booking.cancelation.BookingCancelation.FROM_BOOKING_DETAILS_PAGE;
import static enums.booking.cancelation.BookingCancelation.FROM_BOOKING_LIST;

public class Booking extends GenericUiKeyWords {

    private static final Log log = LogFactory.getLog(Booking.class);

    /**
     * @Author Rim Gammoudi
     **/
   /* public Booking(WebDriver driver) {
        super(driver);

    }

    BookingDetailsPage bookingDetailsPage;


    private final By browsEventsButton = By.xpath("");
    private final By clearBookingLocator =By.xpath("Clear all bookings");
    private final By viewDetailsOfBookingButton =By.xpath("View Details");
    private final By cancelOfBookingEvent =By.xpath("Cancel Booking");
    private final By bookingId =By.xpath("#booking-id");
    private final By EventsDate =By.xpath("//*[@id=\"booking-card\"]/div[1]/div[1]/div[2]/span[1]");
    private final By numberTicketOfEvent =By.xpath("//*[@id=\"booking-card\"]/div[1]/div[1]/div[2]/span[2]");
    private final By cityOfEvent =By.xpath("//*[@id=\"booking-card\"]/div[1]/div[1]/div[2]/span[3]");
    private final By DateOfEventBooking =By.xpath("//*[@id=\"booking-card\"]/div[1]/div[1]/div[2]/span[4]");
    private final By boookingReference =By.xpath("//span[starts-with(@class,\"booking-ref\") ]");
    private final By boookingStatus =By.xpath("confirmed");
    private final By boookingFullName =By.xpath("#customerName");
    private final By boookingEmail =By.xpath("#customer-email");
    private final By boookingPhoneNumber =By.xpath("#phone");
    private final By confirmBooking =By.xpath("#confirm-booking");
    private final By communPathForBookingConfirmation = By.xpath("(//span[@class='font-medium text-gray-900'])");
    private final By confirmBookingReference =By.xpath(communPathForBookingConfirmation + "[1]");
    private final By customerNameLocator =By.xpath(communPathForBookingConfirmation + "[2]");
    private final By ticketLocator =By.xpath(communPathForBookingConfirmation + "[3]");
    private final By totalLocator =By.xpath(communPathForBookingConfirmation + "[4]");
    private final By clearAllButton = By.xpath("//button[text()='Clear all bookings']");
    private final By bookingElements=By.xpath("//div[@class=\"space-y-4 mb-8\"]//div[@data-testid=\"booking-card\"]");
    private final By cancelBookingButton=By.xpath("#cancel-booking-btn");
    private final By viewBookingDetailsButton=By.xpath("//button[text()='View Details']");
    private final By NoBookingTextLocator=By.xpath("//div/h3[text()=\"No bookings yet\"]");
    private final By browseEventsButtonLocator=By.xpath("//div/a/button[text()=\"Browse Events\"]");






//Methods for booking events


    //Perform a booking of an Event
    public void performBookingOfEvent(BookingPojo bookingFields) {
        fillInWebElement(boookingFullName, bookingFields.getCustomerName());
        fillInWebElement(boookingEmail, bookingFields.getCustomerEmail());
        fillInWebElement(boookingPhoneNumber, bookingFields.getCustomerPhone());
        clickInElement(confirmBooking);

    }

    //return the details of confirmation Booking
    public HashMap<String, Object> getTheConfirmationBookingDetails() {
        HashMap<String, Object> mapOfConfirmationBooking = new HashMap<>();
        mapOfConfirmationBooking.put("Booking Ref", extractTextContentOfInput(confirmBookingReference));
        mapOfConfirmationBooking.put("Customer", extractTextContentOfInput(customerNameLocator));
        mapOfConfirmationBooking.put("Tickets", extractTextContentOfInput(ticketLocator));
        mapOfConfirmationBooking.put("Total", extractTextContentOfInput(totalLocator));

        return mapOfConfirmationBooking;
    }

    //Method useful to clear all the booking

    public void clearAllBooking() {

        clickInElement(clearAllButton);

    }

    // Method usefully to verify That the page is cleared after clear all booking
    public boolean verifyThatBookingListIsEmpty() {

        if(!(extractTextContentOfInput(NoBookingTextLocator).equalsIgnoreCase("No bookings yet"))&&(verifyIfWebElementIsDisplayed(browseEventsButtonLocator)))
        {
            log.info("The booking list is fully empty ! ");
            return  false;

        }
  return true;

    }


    //Method useful to calculate the total of booking list
    public int getTheTotalOfBookingElements()
    {

        return findWebElements(bookingElements).size();
    }
    //Method used to verify if the booking event booked exist in the DOM or no
    public boolean verifyIfTheBookedEventExistInListOfBooking(String bookingNameToCancel)
    {
         return verifyIfWebElementIsVisibleInDom(By.xpath("//div[@class=\"space-y-4 mb-8\"]//div[@data-testid=\"booking-card\"]//h3[text()=\"" + bookingNameToCancel + "\"]"));


    }

    //Method used to return the booking event position
    public int returnTheBookingEventPosition(String eventBookedName)
    {


    }





    //Method useful to cancel a specific booking Event
    public void cancelBookingByItsName(String bookingNameToCancel, BookingCancelation bookingCancelation) throws Exception {

        if (bookingCancelation.equals(FROM_BOOKING_LIST)) {
            if (getTheTotalOfBookingElements() != 0) {
                if (verifyIfTheBookedEventExistInListOfBooking(bookingNameToCancel)) {
                    clickInElement(cancelBookingButton);
                } else {
                    throw new IllegalArgumentException("the event booking name doesn't exist");
                }
            } else {

                throw new Exception("The list is already Empty no cancelation available");
            }

        }
        else if(bookingCancelation.equals(FROM_BOOKING_DETAILS_PAGE))
            {
                log.info("The booking's event is removed successfully");

            }
        else
        {
            throw new Exception("The booking cancelation entered is wrong");
        }

    }


    //access booking in event section
    public void performBooking(String bookingName) {
        By bookingElement = By.xpath("//h3[text()='" + bookingName + "']");
        scrollIntoWebElement(bookingElement);


    }

    //Method useful to acess booking details section
    public BookingDetailsPage accessBookingDetailsPage()
    {

        clickInElement(browseEventsiewBookingDetailsButton);
        if(bookingDetailsPage==null)
        {
            bookingDetailsPage=new BookingDetailsPage(driver);
        }
        return bookingDetailsPage;
    }

    //Method useful to browse events
    public void browseEvents()
    {
        clickInElement(browseEventsButtonLocator);
     }


//Method useful to verify That the booking's event is successfully deleted
public boolean verifyThatTheBookingEventIsRemovedFromList()
{
 return true;}

    //Method useful to extract the details of an event

    public HashMap<String,Object> extractDetailsOfAnEvent(String eventName)
    {
        int bookingEventPosition;
         if(getTheTotalOfBookingElements()!=0){

             if(verifyIfTheBookedEventExistInListOfBooking(eventName))

             {
                 bookingEventPosition=returnTheBookingEventPosition(eventName);

             }



         }

        return

    }
}*/



