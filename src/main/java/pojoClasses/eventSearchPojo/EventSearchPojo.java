package pojoClasses.eventSearchPojo;

public class EventSearchPojo {
    /**
     * @Author Rim Gammoudi
     **/


    private String eventCategoryValue;

    private String eventCityValue;


    public EventSearchPojo(String eventCategory, String eventCity) {
        this.eventCategoryValue = eventCategory;

        this.eventCityValue = eventCity;


    }

    // Getters for event serach pojo

    public String getCategorySearchValue() {
        return eventCategoryValue;
    }

    public String getCitySearchValue() {
        return eventCityValue;
    }

    // setters for event serach pojo

    public void setCategorySearchValue(String eventCategorySearch) {
        this.eventCategoryValue = eventCategorySearch;
    }

    public void setCitySearchValue(String eventCitySearch) {
        this.eventCityValue = eventCitySearch;
    }
}
