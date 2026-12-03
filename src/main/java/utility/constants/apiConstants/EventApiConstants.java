package utility.constants.apiConstants;

public class EventApiConstants {

    /**@Author Rim Gammoudi **/

    public static final String EVENT_ENDPOINT="communEventsEndpoint";

    /** event's param name **/
    public static final String ID_PATH_PARAM="id";
    public static final String PAGE_PARAM="page";
    public static final String LIMIT_PARAM="limit";


    /** event's path param value **/
    public static final int ID_PATH_VALUE=2;
    public static final int ID_PATH_VALUE_INEXISTANT=5012;
    public static final String  VALIDATION_FAILED="Validation failed";



    public static final String EVENT_ENDPOINT_BY_PATH_PARAM=EVENT_ENDPOINT+"";

    /***** Conference's type ******/
    public static final String CONFERENCE_CONSTANT="Conference";
    public static final String CONCERT_CONSTANT="Concert";
    public static final String SPORTS_CONSTANT="Sports";
    public static final String WORK_SHOP_CONSTANT="Workshop";
    public static final String FESTIVAL_CONSTANT="Festival";

     /***** Search's type *******/
    public static final String TITLE_CONSTANT="title";
    public static final String DESCRIPTION_CONSTANT="description";
   public static final String VENUE_CONSTANT="venue";

    /** Event's resposnes params **/
    public static final String EVENTS_ID="data.id";
    public static final String EVENT_TITLE="title";
    public static final String EVENT_DESCRIPTION="description";
    public static final String EVENT_CATEGORY="category";
    public static final String EVENT_VENUE="venue";
    public static final String EVENT_CITY="city";
    public static final String EVENT_DATE="eventDate";
    public static final String EVENT_PRICE="price";
    public static final String EVENT_TOTAL_SEAT="totalSeats";
    public static final String EVENT_AVAILABLE_SEAT="availableSeats";
    public static final String EVENT_IMAGE_URL="imageUrl";
    public static final String EVENT_CREATED="createdAt";
    public static final String EVENT_UPDATE="updatedAt";
    public static final String DETAILS_FIELD="details.field";
    public static final String DETAILS_MESSAGE="details.message";















    /** Event's  properties expected values ***/
    public static final String EVENTS_MESSAGE="Event created successfully";













}
