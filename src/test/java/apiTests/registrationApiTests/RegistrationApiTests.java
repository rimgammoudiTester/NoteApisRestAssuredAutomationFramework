/*package apiTests.registrationApiTests;

import eventHubApiPages.authentificationApis.AuthentificationApis;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.assertj.core.api.Assertions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pojoClasses.userPojo.UserPojo;

import java.util.HashMap;
import java.util.Map;

import static apiBasePage.ApiBasePage.log;
import static configUtility.jsonReader.JsonReader.readJson;
import static utility.constants.apiConstants.ApiConstants.*;
import static utility.constants.apiConstants.AuthentificationApiConstants.*;
import static utility.constants.apiConstants.login.constants.LoginConstants.USER_EMAIL;
import static utility.constants.apiConstants.login.constants.LoginConstants.USER_PASSWORD;
import static utility.constants.uiConstants.registrationConstants.RegistrationConstants.DUPLICATED_EMAIL;
import static utility.keyUtilities.GenerateFakeEmailsUtility.generateFakeUsers;

public class RegistrationApiTests extends AuthentificationApis {

    /**
     * @Athor Rim Gammoudi
     *
     */
  /*  UserPojo userPojo;
    Map<String, Object> mapOfFakeUsers = new HashMap<>();
    Map<String, Object> existerUseMap = new HashMap<>();
    String USER_JSON_PATH = "src/main/models/login.json";


    @DataProvider
    public static Object[][] getEmailsValues() {
        return new Object[][]{
                {FIRST_INVALID_EMAIL},
                {SECOND_INVALID_EMAIL},
                {THIRD_INVALID_EMAIL},


        };
    }

    @DataProvider
    public static Object[][] getPasswordValues() {
        return new Object[][]{
                {FIRST_INVALID_PASSWORD},
                {SECOND_INVALID_PASSWORD},
                {THIRD_INVALID_PASSWORD},
                {FOURTH_INVALID_PASSWORD},
                {FIFTH_INVALID_PASSWORD},
                {SEXITH_INVALID_PASSWORD},
                {SEVENTH_INVALID_PASSWORD},
                {EIGHTH_INVALID_PASSWORD}


        };
    }


    @BeforeMethod
    public void initializeAndPrepareData() {
        mapOfFakeUsers = generateFakeUsers();
        userPojo = new UserPojo(mapOfFakeUsers.get(USER_EMAIL).toString(), mapOfFakeUsers.get(USER_PASSWORD).toString());


    }


    //Method useful for register the user with correct Data
    @Test(description = "Test for register user with correct data")
    public void registerUserWithCorrectData() {
        Response res;
        boolean registerSuccess;
        res = login(REGISTER, userPojo);
        Assertions.assertThat(res.getStatusCode()).isEqualTo(CREATED_CODE);
        log.info("The registration api is returning  : " + CREATED_CODE);
        registerSuccess = res.path(SUCCESS_PROPERTY);
        JsonPath registerJsonPath = res.jsonPath();
        registerJsonPath.getList("user");
        Assertions.assertThat(registerSuccess).isTrue().isNotNull();
        Assertions.assertThat(registerJsonPath.get("email").toString()).isEqualTo();


    }

    //Method useful for register the user with invalid email
    @Test(description = "Test for register Email with invalid Email", dataProvider = "getEmailsValues")
    public void registerUserWithInvalidEmail(String email) {
        Response res;
        userPojo.setEmail(email);
        res = login(REGISTER, userPojo);
        String registerErrorMessage;
        boolean registerPropertySuccess;
        Assertions.assertThat(res.getStatusCode()).isEqualTo(BAD_REQUEST_CODE);
        log.info("The registration api with invalid email is returning  : " + BAD_REQUEST_CODE);
        registerPropertySuccess = res.path(SUCCESS_PROPERTY);
        registerErrorMessage = res.path(ERROR_PROPERTY);
        Assertions.assertThat(registerPropertySuccess).isFalse().isNotNull();
        Assertions.assertThat(registerErrorMessage).isNotBlank().isEqualTo(VALIDATION_FAILED);


    }

    //Method useful for register the user with invalid password ( password too short)
    @Test(description = "Test for register user with invalid password", dataProvider = "getPasswordValues")
    public void registerUserWithInvalidPassword(String password) {
        Response res;
        userPojo.setPassword(password);
        String details;
        String message;
        res = login(REGISTER, userPojo);
        Assertions.assertThat(res.getStatusCode()).isEqualTo(BAD_REQUEST_CODE);
        JsonPath detailObject=res.jsonPath();
        if(detailObject.getList("details").isEmpty())
        {
            throw new RuntimeException("the object details should inform user about the non correctness of the password given");
        }
         details=detailObject.getString("field");
        message=detailObject.getString("message");


        log.info("The registration api  with invalid password is returning  : " + BAD_REQUEST_CODE);
        if(password.length()<8)
        {
            Assertions.assertThat();

        }


    }

    //Method useful for register the user with duplicated email
    @Test(description = "Test for register user with existed user")
    public void registerUserWithDuplicatedUser() {
        Response res;
        boolean registerWithDuplicatedUserSuccessValue;
        String duplicationErrorMessage;
        existerUseMap = readJson(USER_JSON_PATH);
        userPojo.setEmail(existerUseMap.get(USER_EMAIL).toString());
        userPojo.setPassword(existerUseMap.get(USER_PASSWORD).toString());
        res = login(REGISTER, userPojo);
        registerWithDuplicatedUserSuccessValue=res.path(SUCCESS_PROPERTY);
        duplicationErrorMessage=res.path(ERROR_PROPERTY);
        Assertions.assertThat(res.getStatusCode()).isEqualTo(BAD_REQUEST_CODE);
        log.info("The registration api with duplicated email  is returning  : " + BAD_REQUEST_CODE);
        Assertions.assertThat(registerWithDuplicatedUserSuccessValue).isFalse().isNotNull();
        Assertions.assertThat(duplicationErrorMessage).isNotBlank().isEqualTo(DUPLICATED_EMAIL);


    }

}*/
