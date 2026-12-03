package eventHubUiPages.addEventsPage;/*package eventHubUiPages.addEventsPage;
import enums.addEvent.AddEvent;
import enums.deleteEvent.DeleteEvent;
import enums.editEventForm.EditEventForm;
import genericUiKeywords.GenericUiKeyWords;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pojoClasses.eventPojo.EventFormPojo;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;
import static enums.deleteEvent.DeleteEvent.DELETE_EVENT;
import static enums.editEventForm.EditEventForm.*;
import static utility.constants.uiConstants.eventFormFieldsConstants.EventFormFieldsConstants.*;

public class AddEvents extends GenericUiKeyWords {
    /**
     * @Author Rim Gammoudi
     **/


   /* private final By eventTitle = By.xpath("#event-title-input");
    private final By description = By.xpath("Describe the event…");
    private final By categoryList = By.xpath("#category");
    private final By city = By.xpath("#city");
    private final By venue = By.xpath("#venue");
    private final By dateTime = By.xpath("#event-date-&-time");
    private final By priceOfEvent = By.xpath("#price-($)");
    private final By totalSeatOfEvent = By.xpath("#total-seats");
    private final By imageUrlOfEvent = By.xpath("#image-url-(optional)");
    private final By addEvent =By.xpath("#add-event-btn");
    private final By tableOfEvent = By.xpath("//div/table[@class=\"w-full text-sm\"]");
    private final By modifyEventButton = By.xpath("//button[text()=\"\uD83D\uDCBE Update Event\" and @id=\"add-event-btn\"]");
    private final By cancelEditButton = By.xpath("//button[text()=\"Cancel edit\" ]");
    private final By deleteEventButton = By.xpath("delete-event-btn");
    private final By confirmTheDeleteOfEvent = By.xpath("confirm-dialog-yes");
    private final By cancelTheDelete = By.xpath("//button[text()=\"Cancel\"]");


    public AddEvents(WebDriver driver) {
        super(driver);
        performActionFromMapKeys();
    }


    private Map<String, Consumer<EventFormPojo>> actionToFill = new LinkedHashMap<>();


    public int searchForEventInTableList(String eventName) {

        return 3;
    }


    public void performActionFromMapKeys() {
        actionToFill.put(TITLE_OF_EVENT, (EventP) -> {
            fillInWebElement(eventTitle, EventP.getEventTitle());
        });
        actionToFill.put(EVENT_DESCRIPTION, (EventP) -> {
            fillInWebElement(description, EventP.getDescription());
        });
        actionToFill.put(EVENT_CATEGORY, (EventP) -> {
            fillInWebElement(categoryList, EventP.getCategory());
        });
        actionToFill.put(EVENT_CITY, (EventP) -> {
            fillInWebElement(city, EventP.getCity());
        });
        actionToFill.put(EVENT_VENUE, (EventP) -> {
            fillInWebElement(venue, EventP.getVenue());
        });
        actionToFill.put(EVENT_DATE_AND_TIME, (EventP) -> {
            fillInWebElement(dateTime, EventP.getEventDateAndTime());
        });
        actionToFill.put(EVENT_PRICE, (EventP) -> {
            fillInWebElement(priceOfEvent, String.valueOf(EventP.getThePrice()));
        });
        actionToFill.put(TOTAL_SEAT, (EventP) -> {
            fillInWebElement(totalSeatOfEvent, String.valueOf(EventP.getTotalSeat()));
        });
        actionToFill.put(IMAGE_URL, (EventP) -> {
            fillInWebElement(imageUrlOfEvent, EventP.getTheImageUrl());
        });

    }


    //Method usefull to add an event
    public void addEvent(EventFormPojo eventForm, AddEvent addTheEvent) {

        if(addTheEvent.equals("FILL_IN_ALL_FIELDS"))
        {
        fillInWebElement(eventTitle, eventForm.getEventTitle());
        fillInWebElement(description, eventForm.getDescription());
        fillInWebElement(categoryList, eventForm.getCategory());
        fillInWebElement(city, eventForm.getCity());
        fillInWebElement(venue, eventForm.getVenue());
        fillInWebElement(dateTime, eventForm.getEventDateAndTime());
        fillInWebElement(priceOfEvent, String.valueOf(eventForm.getThePrice()));}
        else if (addTheEvent.equals("FILL_IN_FIELD")) {
            System.out.println("bloc process");

        }
        clickInElement(addEvent);

    }

    //Method useful to map in the hashmap of event fields by the field given by the user

    public void fillInForm(String eventFieldToUpdate, EventFormPojo eventForm) {
        Consumer<EventFormPojo> actions = actionToFill.get(eventFieldToUpdate);
        if (actions == null) {
            throw new IllegalArgumentException("the field given is wrong, doesn't exist in the form ");
        } else {
            actions.accept(eventForm);
        }


    }

    //Method useful to fill in all the event Field

    public void fillInALLTheEventForm(EventFormPojo eventFromPojo) {
        actionToFill.values().forEach(actionToFill -> actionToFill.accept(eventFromPojo));

    }

    //Method useful to edit the event Form switch if the user wanted all fields or by field
    public void editTheEventFormByFieldOrAllFields(EditEventForm editEventForm, EventFormPojo eventFromPojo, String eventFieldToUpdate) {

        if (editEventForm == null) {
            throw new IllegalArgumentException("the action of edit event form given isn't correct");
        } else {
            if (editEventForm.equals(EDIT_ALL)) {

                fillInALLTheEventForm(eventFromPojo);
            } else if (editEventForm.equals(EDIT_BY_FIELD)) {
                fillInForm(eventFieldToUpdate, eventFromPojo);
            }

        }
    }


    //Method useful to click in edit button after updating event form

    public void performUpdateEventOrCancelTheUpdate(EditEventForm editEventForm) {

        if (editEventForm == null) {
            throw new IllegalArgumentException("the action of edit event form given isn't correct");
        } else {
            if (editEventForm.equals(EDIT)) {

                clickInElement(modifyEventButton);
            } else if (editEventForm.equals(CANCEL_EDIT)) {
                clickInElement(cancelEditButton);

            }
        }

    }


    //Method useful to delete an event
    public void deleteAnEvent(String eventName, DeleteEvent deleteEvent) {
        if (eventName.isEmpty()) {
            throw new RuntimeException("the event name given  cannot be empty !!");
        } else {

            int indexOfEventInTable = searchForEventInTableList(eventName);
            By rowToDeleteLocator =By.xpath(tableOfEvent + "/tbody/tr" + "[" + indexOfEventInTable + "]");
           // findWebElement(rowToDeleteLocator).scrollIntoViewIfNeeded();
            clickInElement(deleteEventButton);
            if (deleteEvent != null) {
                if (deleteEvent.equals(DELETE_EVENT)) {
                    clickInElement(confirmTheDeleteOfEvent);
                } else {
                    clickInElement(cancelTheDelete);
                }
            }

        }


    }

    //Method useful to get the total of all events
    public int getTheTotalOfEvents() {
        int numberOfEvent;
        By rowsLocator = By.xpath(tableOfEvent + "/tbody/tr");
        return numberOfEvent = findWebElements(rowsLocator).size();
    }


    //Method useful to extract the confirmation message of creating an event//editing event//deleting event

    public String extractTheEventConfirmationMessages() {

        return "";

    }

    //Methods extract details of the event
    public String extractDetailsOfEvent() {

        return "";
    }


}*/
