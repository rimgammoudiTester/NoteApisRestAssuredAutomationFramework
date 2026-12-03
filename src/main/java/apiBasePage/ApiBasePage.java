package apiBasePage;

import eventHubApiPages.authentificationApis.AuthentificationApis;
import io.restassured.response.Response;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pojoClasses.userPojo.UserPojo;
import org.assertj.core.api.Assertions;


import java.util.HashMap;

import static configUtility.propertyReader.PropertyReader.getPropertyFromConfigFile;
import static configUtility.propertyReader.PropertyReader.readPropertyNameFromConfigFile;
import static utility.constants.apiConstants.ApiConstants.LOGIN;
import static utility.constants.apiConstants.ApiConstants.USER_CONSTANT;
import static utility.constants.uiConstants.loginConstants.USER_EMAIL;
import static utility.constants.uiConstants.loginConstants.USER_PASSWORD;

public class ApiBasePage {
    public static final Log log = LogFactory.getLog(ApiBasePage.class);

    /**
     * @Author Rim Gammoudi
     */
    public static String token;
    AuthentificationApis authentif;
    UserPojo userPojo;


    //Method useful to generate access Token
    @BeforeClass()
    public void generateToken() {
        authentif = new AuthentificationApis();
        readPropertyNameFromConfigFile();
        userPojo = new UserPojo(getPropertyFromConfigFile(USER_EMAIL), getPropertyFromConfigFile(USER_PASSWORD));
        Response res = authentif.login(getPropertyFromConfigFile(USER_CONSTANT) + getPropertyFromConfigFile(LOGIN), userPojo);
        token = res.path("data.token");
        Assertions.assertThat(token).isNotBlank();
        log.info("The token generated of current user is : " + token);

    }
    //Method useful to set up the headers for apis

    public HashMap<String, String> intializeTheHeaders() {
        HashMap<String, String> headers = new HashMap<>();
        headers.put("x-auth-token",token);
        headers.put("Content-Type", "application/json");
        System.out.println(headers);
      return headers;
    }

    @AfterClass
    public void killTheToken() {

        if (!token.isEmpty()) {

            log.info("the token is killed ");
        }
    }


}
