package pojoClasses.registrationPojo;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RegistrationPojo {
    /**
     * @author Rim Gammoudi
     */
    @JsonProperty("email")
    private String email;
    @JsonProperty("password")
    private String password;


    public RegistrationPojo(String email, String password) {
        this.email = email;
        this.password = password;

    }

    /**
     * Getters of Registartaion pojo
     *
     */
    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }



    /**
     * Setters of Registartaion pojo
     *
     */

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}
