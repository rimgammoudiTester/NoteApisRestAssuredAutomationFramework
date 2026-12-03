package ClientUITests.addEventTests;/*package ClientUITests.addEventTests;

import bases.uiBase.UiBase;
import enums.addEvent.AddEvent;
import enums.deleteEvent.DeleteEvent;
import enums.editEventForm.EditEventForm;
import eventHubUiPages.addEventsPage.AddEvents;
import org.assertj.core.api.Assertions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pojoClasses.eventPojo.EventFormPojo;

import java.util.HashMap;

import static enums.addEvent.AddEvent.FIELD;
import static enums.deleteEvent.DeleteEvent.CANCEL_DELETE_EVENT;
import static enums.deleteEvent.DeleteEvent.DELETE_EVENT;
import static enums.editEventForm.EditEventForm.EDIT_ALL;
import static enums.editEventForm.EditEventForm.EDIT_BY_FIELD;
import static utility.constants.uiConstants.eventFormFieldsConstants.EventFormFieldsConstants.*;

public class AddEventsTests extends UiBase {
    /**
     * @Author Rim Gammoudi
     */

    /*EventFormPojo eventFromPojo;
    AddEvents addEventClass;
    HashMap<String, Object> mapOfEventPojoClass;

    @DataProvider
    public static Object[][] getTheEditEnumKeyEditEventByFieldOrAll() {
        return new Object[][]{
                {EDIT_BY_FIELD, TITLE_OF_EVENT},
                {EDIT_BY_FIELD, EVENT_DESCRIPTION},
                {EDIT_BY_FIELD, EVENT_CATEGORY},
                {EDIT_BY_FIELD, EVENT_CITY},
                {EDIT_BY_FIELD, EVENT_VENUE},
                {EDIT_BY_FIELD, EVENT_DATE_AND_TIME},
                {EDIT_BY_FIELD, EVENT_PRICE},
                {EDIT_BY_FIELD, TOTAL_SEAT},
                {EDIT_BY_FIELD, IMAGE_URL},
                {EDIT_ALL}

        };
    }

    @DataProvider
    public static Object[][] getDeleteEventConfirmationAnswer() {
        return new Object[][]{
                {DELETE_EVENT},
                {CANCEL_DELETE_EVENT}

        };
    }

    @DataProvider
    public static Object[][] getRequiredFieldsForAddEvent() {
        return new Object[][]{
                {TITLE_OF_EVENT, FIELD},
                {EVENT_CITY, FIELD},
                {EVENT_VENUE, FIELD},
                {EVENT_DATE_AND_TIME, FIELD},
                {EVENT_PRICE, FIELD},
                {TOTAL_SEAT, FIELD}


        };
    }

    @BeforeClass
    public void intializeClasses() {
        eventFromPojo = new EventFormPojo(mapOfEventPojoClass);
        addEventClass = new AddEvents(driver);


    }

    @DataProvider
    public Object[][] getTheErrorMessageForBookingFields() {

        return new Object[][]{{}

        };
    }


    @DataProvider
    public Object[][] getTheDetailsOfEvent() {

        return new Object[][]{{}

        };
    }


    @DataProvider
    public Object[][] getTheFieldToModifyForEvent() {

        return new Object[][]{
                {TITLE_OF_EVENT},
                {EVENT_DESCRIPTION},
                {EVENT_CATEGORY},
                {EVENT_CITY},
                {EVENT_VENUE},
                {EVENT_DATE_AND_TIME},
                {EVENT_PRICE},
                {TOTAL_SEAT},
                {IMAGE_URL},


        };

    }

    //Method useful to modify an existant event by a given field
    @Test(description = "modifying the event By field", dataProvider = "getTheFieldToModifyForEvent")
    public void modifyAddedEventByField(String eventField) {
        addEventClass.fillInForm(eventField, eventFromPojo);
        Assertions.assertThat("not yest constructed").isEqualTo("not yet develpoed");

    }

    //Method useful to modify an existnt event (all fields)
    @Test(description = "modify the event ", dataProvider = "getTheEditEnumKeyEditEventByFieldOrAll")
    public void modifyAddedEvent(EditEventForm editEventForm, String valueToModify) {
        addEventClass.editTheEventFormByFieldOrAllFields(editEventForm, eventFromPojo, valueToModify);
        //**assertion from api modify event
        Assertions.assertThat("still in the construction").isEqualTo("still in construction");
        //assertion from uI CHECK If the value is changed
        Assertions.assertThat("still in the construction").isEqualTo("still in construction");


    }

    //Method useful to  calculate and display the number of existing event
    @Test(description = "calculate the number of existing event in list")
    public void getTheEventNumber() {
        int totalOfEvent;
        totalOfEvent = addEventClass.getTheTotalOfEvents();
        //**assertion from api get all list and calculate the number of event
        Assertions.assertThat("still in the construction").isEqualTo("still in construction");
        //assertion from uI CHECK If the value number of totalevent = the expected total event
        Assertions.assertThat(totalOfEvent).isEqualTo(7);


    }

    //Method useful to delete an existant event
    @Test(description = "delete a given event", dataProvider = "getDeleteEventConfirmationAnswer")
    public void deleteAnEvent(DeleteEvent deleteEventAnswer) {
        addEventClass.deleteAnEvent("eventname", deleteEventAnswer);
        if (deleteEventAnswer.equals(DELETE_EVENT)) {
            //Assertion from API directly the event do not exist when we send delete request
            Assertions.assertThat("still under construction");
        } else if (deleteEventAnswer.equals(CANCEL_DELETE_EVENT)) {
            //Assertion from UI the event disspear from table
            Assertions.assertThat("still under construction");
        }

    }

    //Method useful to extract  informations of an event from event list
    @Test(description = "add event with letting required fields empty", dataProvider = "getRequiredFieldsForAddEvent")
    public void verifyThatTheAddEventCannotBePerformedWithoutTheRequiredFields(String fieldOfEventForm, AddEvent addEvent) {
        addEventClass.addEvent(eventFromPojo, addEvent, fieldOfEventForm);
        //assert that the error message is displayed while not typing in the required fields
        Assertions.assertThat("").isEqualTo("");


    }


    //Method useful to extract  informations of an event from event list
    @Test(description = "extract information of an event")
    public void extractInformationsOfEventFromList() {


    }

    //Method useful to verify that the limit of adding the event is 12
    @Test(description = "verify that the limit of performing add event = 12")
    public void verifyThatTheLimitOfAddingEventIsTwelve() {
        addEventClass.extractDetailsOfEvent();
        //Assert the details extracted is equal to the expected ones

    }


}*/
