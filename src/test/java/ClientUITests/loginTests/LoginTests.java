package ClientUITests.loginTests;

/*import bases.uiBase.UiBase;
import eventHubUiPages.authentificationPages.Authentifications;
import org.assertj.core.api.Assertions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import static utility.constants.uiConstants.UiConstants.API_DOCUMENTATION_URL;
import static utility.constants.uiConstants.eventHomePageLinksConstants.EventHomePageLinksConstants.HOME_PAGE_URL;
import static utility.constants.uiConstants.loginConstants.*;


public class LoginTests extends UiBase {
    /**
     * @Author Rim Gammoudi
     */

   /* Authentifications login;

    @BeforeClass
    public void initializeLoginClass() {
        login = new Authentifications(driver);

    }


    @DataProvider
    public Object[][] getTheLinksOfLoginPage() {

        return new Object[][]{
                {REGISTRATION},
                {API_DOCUMENTATION_URL}

        };
    }


    @DataProvider
    public Object[][] getWrongAuthentificationCredentinals() {

        return new Object[][]
                {
                        {WRONG_USER_EMAIL},
                        {WRONG_USER_PASSWORD}
                };
    }

    //Method useful to establish authentification
    @Test(description = "Test for verifying the login functionality with both correct and wrong data  ")
    public void authentifyUser() {
        login.login(getPropertyFromConfigFile(USER_EMAIL), getPropertyFromConfigFile(USER_PASSWORD));
        //Method useful to verify that the actual url is similar to the expected url Login
        Assertions.assertThat(driver.getCurrentUrl()).isEqualTo(HOME_PAGE_URL);
        log.info("the actual url is same as homePageUrl" + HOME_PAGE_URL);
        //Method useful to verify the api of login response, the api response should contain the access Token


    }


    @Test(dataProvider = "getTheLinksOfLoginPage", description = "")
    public void verifylinksacccesstheadequatepage() {

        log.info("Verifying that the links are successful directing to the correct page");

    }


}*/
