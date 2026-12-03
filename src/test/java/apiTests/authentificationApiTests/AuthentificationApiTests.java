/*package apiTests.authentificationApiTests;

import enums.login.credentinals.type.loginCredentials;
import eventHubApiPages.authentificationApis.AuthentificationApis;
import io.restassured.response.Response;
import org.assertj.core.api.Assertions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pojoClasses.userPojo.UserPojo;

import java.util.LinkedHashMap;

import static configUtility.jsonReader.JsonReader.readJson;
import static configUtility.propertyReader.PropertyReader.getPropertyFromConfigFile;
import static enums.login.credentinals.type.loginCredentials.EMAIL_CREDENTIALS;
import static enums.login.credentinals.type.loginCredentials.PASSWORD_CREDENTIALS;
import static utility.constants.apiConstants.ApiConstants.*;
import static utility.constants.apiConstants.login.constants.LoginConstants.*;

public class AuthentificationApiTests extends AuthentificationApis {

    UserPojo userPojo;
    LinkedHashMap<String, Object> loginMap;
    boolean successPropertyValue;


    @BeforeClass
    public void initializeTheNecessaryClass() {
        String USER_JSON_PATH = "src/main/models/login.json";
        loginMap = readJson(USER_JSON_PATH);
        userPojo = new UserPojo(loginMap.get(USER_EMAIL).toString(), loginMap.get(USER_PASSWORD).toString());
    }


    @DataProvider
    public static Object[][] getTheIncorrectCredentials() {
        return new Object[][]{
                {WRONG_USER_EMAIL,},
                {WRONG_USER_PASSWORD,}

        };
    }



    //Method useful to verify that the api is successfully returning 200 while authenticating the user
    @Test(description = "Test for verifying the login functionality with correct data")
    public void authentifyUser() {
        int responseCode;
        Response res;
        String token;
        String userEmail;
        log.info("Feature of verifying that the login api with the correct user and correct password work as expected and return token");
        res = login(getPropertyFromConfigFile(LOGIN_USER_ENDPOINT), userPojo);
        responseCode = res.getStatusCode();
        log.info("Verifying the code status of The login's response is same as expected or no");
        Assertions.assertThat(responseCode).isEqualTo(SUCCESS_CODE);
        successPropertyValue = res.path(SUCCESS_PROPERTY);
        token = res.path(TOKEN_PROPERTY);
        userEmail = res.path(USER_EMAIL_PROPERTY);
        log.info("The login's api is successfully working fine and returning 200 OK");
        Assertions.assertThat(successPropertyValue).isTrue();
        log.info("The success property of the api response is successfully returning true");
        Assertions.assertThat(token).isNotNull();
        log.info("The token is successfully returned by the api");
        Assertions.assertThat(userEmail).isEqualTo(userPojo.getEmail());
        log.info("The login api is successfully returning the same Email given ");

    }


    @Test(description = "This Test is to verify that the api's response return errors with wrong  credentials ", dataProvider = "getTheIncorrectCredentials")
    public void authentifyUserWithIncorrectData(loginCredentials loginCredentials, String userCredentialToChange) {
        Response res;
        String errorValue;
        if (loginCredentials.equals(EMAIL_CREDENTIALS)) {
            log.info("Feature of verifying that the login api return error code and 404 with wrong email");
            userPojo.setEmail(userCredentialToChange);
            res = login(getPropertyFromConfigFile(LOGIN_USER_ENDPOINT), userPojo);
            Assertions.assertThat(res.getStatusCode()).isEqualTo(NOT_FOUND_CODE);
            log.info("The login api is successfully returning 404 with wrong email");
            successPropertyValue = res.path(SUCCESS_PROPERTY);
            errorValue = res.path(ERROR_PROPERTY);
            Assertions.assertThat(successPropertyValue).isFalse();
            log.info("The success property of the api response is successfully returning false");
            Assertions.assertThat(errorValue).isEqualTo(USER_NOT_FOUND_CODE);
            log.info("The code error returning by the login api is successfully the same as expected" + USER_NOT_FOUND_CODE);


        }
        if (loginCredentials.equals(PASSWORD_CREDENTIALS)) {
            log.info("Feature of verifying that the login api return error code and 400 with wrong password");
            userPojo.setPassword(userCredentialToChange);
            res = login(getPropertyFromConfigFile(LOGIN_USER_ENDPOINT), userPojo);
            Assertions.assertThat(res.getStatusCode()).isEqualTo(BAD_REQUEST_CODE);
            log.info("The login api is successfully returning 400 with wrong password");
            successPropertyValue = res.path(SUCCESS_PROPERTY);
            errorValue = res.path(ERROR_PROPERTY);
            Assertions.assertThat(successPropertyValue).isFalse();
            log.info("The success property of the api response is successfully returning false");
            Assertions.assertThat(errorValue).isEqualTo(INVALID_CREDENTIALS_CODE);
            log.info("The code error returning by the login api is successfully the same as expected" + INVALID_CREDENTIALS_CODE);


        }


    }
}*/



