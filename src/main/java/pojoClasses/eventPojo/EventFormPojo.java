package pojoClasses.eventPojo;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

public class EventFormPojo {
    /**
     * @Author Rim Gammoudi
     **/
    @JsonProperty("title")
    private String eventTitle;
    @JsonProperty("description")
    private String description;
    @JsonProperty("category")
    private String category;
    @JsonProperty("city")
    private String city;
    @JsonProperty("venue")
    private String venue;
    @JsonProperty("eventDate")
    private String eventDateAndTime;
    @JsonProperty("totalSeats")
    private int totalSeat;
    @JsonProperty("price")
    private float price;
    @JsonProperty("imageUrl")
    private String imageUrl;


    public EventFormPojo(Map<String, Object> map) {
        this.eventTitle = map.get("eventTitle").toString();
        this.description = map.get("description").toString();
        this.category = map.get("category").toString();
        this.city = map.get("city").toString();
        this.venue = map.get("venue").toString();
        this.eventDateAndTime = map.get("eventDateAndTime").toString();
        this.totalSeat = (int) map.get("totalSeat");
        this.price = (float) map.get("price");
        this.imageUrl = map.get("imageUrl").toString();


    }

    public String getEventTitle() {
        return eventTitle;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public String getCity() {
        return city;
    }

    public String getVenue() {
        return venue;
    }

    public String getEventDateAndTime() {
        return eventDateAndTime;
    }

    public int getTotalSeat() {
        return totalSeat;
    }

    public float getThePrice() {
        return price;
    }

    public String getTheImageUrl() {
        return imageUrl;
    }

    public void setTheEventTitle(String eventTitle) {
        this.eventTitle = eventTitle;
    }

    public void setTheDescription(String description) {
        this.description = description;
    }


    public void setCategory(String category) {
        this.category = category;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public void setEventDate(String eventDateAndTime) {
        this.eventDateAndTime = eventDateAndTime;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public void setTotalSeat(int totalSeat) {
        this.totalSeat = totalSeat;
    }

    public void setTheImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

}
