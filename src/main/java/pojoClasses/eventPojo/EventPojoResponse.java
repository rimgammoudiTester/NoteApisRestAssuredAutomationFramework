package pojoClasses.eventPojo;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EventPojoResponse {


    @JsonProperty("data.id")
    private int id;
    @JsonProperty("data.title")
    private String titleResponse;
    @JsonProperty("data.description")
    private String descriptionResponse;
    @JsonProperty("data.category")
    private String categoryResponse;
    @JsonProperty("data.city")
    private String cityResponse;
    @JsonProperty("data.venue")
    private String venueResponse;
    @JsonProperty("data.eventDate")
    private String eventDateAndTime;
    @JsonProperty("data.totalSeats")
    private int totalSeats;
    @JsonProperty("data.availableSeats")
    private int availableSeatsResponse;
    @JsonProperty("data.price")
    private float priceResponse;
    @JsonProperty("data.imageUrl")
    private String imageUrlResponse;
    @JsonProperty("data.isStatic")
    private boolean isStaticResponse;
    @JsonProperty("data.userId")
    private int userIdResponse;
    @JsonProperty("data.createdAt")
    private String createdAtResponse;
    @JsonProperty("data.updatedAt")
    private String updatedAtResponse;


    public EventPojoResponse() {

    }

    public int getEventId() {
        return id;
    }

    public String getEventTitle() {
        return titleResponse;
    }

    public String getDescription() {
        return descriptionResponse;
    }

    public String getCategory() {
        return categoryResponse;
    }

    public String getCity() {
        return cityResponse;
    }

    public String getVenue() {
        return venueResponse;
    }

    public String getEventDateAndTime() {
        return eventDateAndTime;
    }

    public int getTotalSeat() {
        return totalSeats;
    }

    public int getTheAvailableSeat() {
        return availableSeatsResponse;
    }


    public String getTheImageUrl() {
        return imageUrlResponse;
    }

    public float getPrice() {
        return priceResponse;
    }

    public boolean getIsStaticResponse() {
        return isStaticResponse;
    }

    public String getCreatedAtResponse() {
        return createdAtResponse;
    }

    public String getUpdateAtResponse() {
        return updatedAtResponse;
    }

    public int userIdResponse() {
        return userIdResponse;
    }


    public void setTheId(int id) {
        this.id = id;
    }

    public void setTheEventTitle(String eventTitle) {
        this.titleResponse = eventTitle;
    }

    public void setTheDescription(String description) {
        this.descriptionResponse = description;
    }


    public void setCategory(String category) {
        this.categoryResponse = category;
    }

    public void setCity(String city) {
        this.cityResponse = city;
    }

    public void setVenue(String venue) {
        this.venueResponse = venue;
    }

    public void setEventDate(String eventDateAndTime) {
        this.eventDateAndTime = eventDateAndTime;
    }

    public void setPrice(float price) {
        this.priceResponse = price;
    }

    public void setIsStaticResponse(boolean isStatic) {
        isStaticResponse = isStatic;
    }

    public void setTotalSeat(int totalSeat) {
        this.totalSeats = totalSeat;
    }

    public void setTheImageUrl(String imageUrl) {
        this.imageUrlResponse = imageUrl;
    }

    public void setTheAvailableSeats(int availableSeats) {
        this.availableSeatsResponse = availableSeats;
    }

    public void setTheCreatedAtDate(String createdAtDate) {
        this.createdAtResponse = createdAtDate;
    }

    public void setTheUpdateAtResponse(String upDatedAtDate) {
        this.updatedAtResponse = upDatedAtDate;
    }

    public void setTheUserId(int userID) {
        userIdResponse = userID;

    }

}
