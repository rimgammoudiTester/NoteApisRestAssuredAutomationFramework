package ClientUITests.registartionTests;/*package ClientUITests.registartionTests;
import bases.uiBase.UiBase;
import enums.resgistartionEnum.RegistrationEnum;
import eventHubUiPages.authentificationPages.Authentifications;
import eventHubUiPages.registartionPage.Registration;
import org.assertj.core.api.Assertions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pojoClasses.registrationPojo.RegistrationPojo;
import static enums.resgistartionEnum.RegistrationEnum.*;
import static utility.constants.uiConstants.UiConstants.*;
import static utility.constants.uiConstants.eventHomePageLinksConstants.EventHomePageLinksConstants.HOME_PAGE_URL;
import static utility.constants.uiConstants.loginConstants.USER_EMAIL;
import static utility.constants.uiConstants.loginConstants.USER_PASSWORD;
import static utility.constants.uiConstants.registrationConstants.RegistrationConstants.*;

public class RegistrationTests extends UiBase {
    /**
     * @Author Rim Gammoudi
     */

  /*  RegistrationPojo registrationPojo;
    Registration registration;
    Authentifications login;

    private final String wrongEmail = "emailwrong.me";
    private final String wrongConfirmPassword = "wrongRegsitrationData";


    @BeforeClass
    public void intializethenecessaryclassesforregsitrationtests() {
        registrationPojo = new RegistrationPojo("rimgamoudi111@gmail.com", "amira@123456789A", "amira@123456789A");
        login = new Authentifications(driver);
        login.login(USER_EMAIL,USER_PASSWORD);
        registration = new Registration(driver);
        login.acessToRegister();
    }

    @DataProvider
    public Object[][] getTheWrongRegistrationPassword() {

        return new Object[][]{
                {LENGHT_PASSWORD_NOT_RESPECTED},
                {UPPER_CASE_MISSING},
                {NUMBER_MISSING},
                {SPECIAL_CHARACTER_MISSING}


        };
    }

    @DataProvider
    public Object[][] getTheLinksOfRegistrationPage() {

        return new Object[][]{
                {SIGN_IN_LINK},
                {API_SWAGGER},
                {EXPLORE_RAHUL_CORSES},
                {EXPLORE_SKILL_ASSESMENTS}
        };
    }


    @Test(description = "Test registration with correct email and correct password")
    public void registerUserWithCorrectData()
    {
        registration.registerUser(registrationPojo);
        //Assert from api resgistration
        log.info("the registration id done succesffuly from api register");
        //Assert from UI display message registration is successfully proceeded
        log.info("the registration message is succesfully displayed : ");

        //Assert from ui user should successfully log in
        Assertions.assertThat(driver.getCurrentUrl()).isEqualTo(HOME_PAGE_URL);
        log.info("after registration done succesfully , the login is succesfully directing to the  expected url : ");


    }

    @Test(dataProvider = "getTheWrongRegistrationPassword", description = "Test useful for check no registartion is done with wrong data, for wrong data a descriptive message should be displayed to inform user")
    public void registerUserWithIncorrectData(String wrongPassword) {
        login.login(USER_EMAIL,USER_PASSWORD);
        registrationPojo.setPassword(wrongPassword);
        registration.registerUser(registrationPojo);

        //Assert from api registration
        log.info("the registration id done succesffuly from api register");

    }

    @Test(description = "Check the error message is displayed while user give a wrong email format")
    public void checkTheDisplayOfErrorMessageWhenTheUserGiveWrongEmail() {

        registrationPojo.setEmail(wrongEmail);
        registration.registerUser(registrationPojo);
        Assertions.assertThat(registration.extractErrorMessageFromRegistrationForm(Email_ERROR_MESSAGE)).isEqualTo(emailErrorMessage);

    }

    @Test(description = "Test to check the click to links in registration page is successfully access to the appropriate pages", dataProvider = "getTheLinksOfRegistrationPage")
    public void verifylinksacccesstheadequatepage(RegistrationEnum linkOfPage) {

        registration.acessLinks(linkOfPage);
        if (linkOfPage.equals(SIGN_IN_LINK)) {
            Assertions.assertThat(driver.getCurrentUrl()).isEqualTo(LOGIN_URL);

        } else if (linkOfPage.equals(API_SWAGGER)) {
            Assertions.assertThat(driver.getCurrentUrl()).isEqualTo(API_DOCUMENTATION_URL);

        } else if (linkOfPage.equals(EXPLORE_RAHUL_CORSES)) {
            Assertions.assertThat(driver.getCurrentUrl()).isEqualTo(RAHUL_ACADEMY_CORSE_URL);

        } else if (linkOfPage.equals(EXPLORE_SKILL_ASSESMENTS)) {
            Assertions.assertThat(driver.getCurrentUrl()).isEqualTo(EXPLORE_ASSESMENTS_URL);

        }

    }

    @Test(description = "Check the error message displayed while the confirmation message not matching the password")
    public void checkTheDisplayOfErrorMessageWhenTheConfirmationPasswordNotMatchingThePassword() {
        registrationPojo.setConfirmPassword(wrongConfirmPassword);
        registration.registerUser(registrationPojo);
        Assertions.assertThat(registration.extractErrorMessageFromRegistrationForm(CONFIRM_PASSWORD_ERROR_MESSAGE)).isEqualTo(wrongConfirmPassword);


    }


}*/
