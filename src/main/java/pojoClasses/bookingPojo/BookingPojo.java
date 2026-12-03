package pojoClasses.bookingPojo;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

public class BookingPojo {

    /**
     * @Author Rim Gammoudi
     **/

    @JsonProperty("eventId")
    private int eventId;
    @JsonProperty("quantity")
    private int bookingQuantity;
    @JsonProperty("customerName")
    private String customerName;
    @JsonProperty("customerEmail")
    private String customerEmail;
    @JsonProperty("customerPhone")
    private String customerPhone;

    public BookingPojo(Map<String, Object> bookingMap) {
        this.eventId = (int) bookingMap.get("eventId");
        this.bookingQuantity = (int) bookingMap.get("quantity");
        this.customerName = bookingMap.get("customerName").toString();
        this.customerEmail = bookingMap.get("customerEmail").toString();
        this.customerPhone = bookingMap.get("customerPhone").toString();

    }

    //Method useful to extract booking fields

    public int getEventId() {
        return eventId;
    }

    public int getBookingQuantity() {
        return bookingQuantity;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    // Update values of booking params
    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public void setBookingQuantity(int quantity) {
        this.bookingQuantity = quantity;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }


}
