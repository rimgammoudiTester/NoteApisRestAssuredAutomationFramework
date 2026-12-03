package eventHubUiPages.registartionPage;
import enums.resgistartionEnum.RegistrationEnum;
import genericUiKeywords.GenericUiKeyWords;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pojoClasses.registrationPojo.RegistrationPojo;
import java.util.LinkedHashMap;
import java.util.function.Consumer;
import java.util.function.Function;
import static enums.resgistartionEnum.RegistrationEnum.*;

public class Registration extends GenericUiKeyWords {
    /**
     * Author
     * Rim Gammoudi
     */


    public Registration(WebDriver driver) {
        super(driver);
        performTheAppropriateActionForRegistrationLinks();
        performTheAppropriateActionForRegistrationErrorMessages();
    }

    LinkedHashMap<Object, Consumer<String>> mapOfLinks = new LinkedHashMap<>();
    LinkedHashMap<Object, Function<Object, String>> mapOfRegisterationErrorMessage = new LinkedHashMap<>();


    //Locators for Registration page

    private final By emailForRegistration = By.xpath("#register-email");
    private final By passwordForRegistration = By.xpath("#register-password");
    private final By confirmPassword =By.xpath("Repeat your password");
    private final By createAccountButtton =By.xpath("#register-btn");
    private final By signInLinkLocator = By.xpath("Sign in");
    private final By apiDocumentationSwaggerLocator =By.xpath("(//a[text()=\"API Documentation (Swagger)\"])[2]");
    private final By exploreCorsesLocator = By.xpath("//a[text()=\"Explore all courses at RahulShettyAcademy.com\"]");
    private final By exploreAssesmentsLocator = By.xpath("//a[text()=\"Explore Skill Assessments — QA Job Hiring Platform\"]");
    private final By emailMessageLoactor =By.xpath("//input[@id=\"register-email\"]");
    private final By passwordMessageLoactor = By.xpath("(//p[@class=\"mt-1 text-xs text-red-600\"])[2]");
    private final By confirmationPasswordMessageLoactor =By.xpath("(//p[@class=\"mt-1 text-xs text-red-600\"])[3]");


    /**
     * Methods for registration
     **/

    public void performTheAppropriateActionForRegistrationLinks() {
        mapOfLinks.put(SIGN_IN_LINK, String -> {
            clickInElement(signInLinkLocator);

        });
        mapOfLinks.put(API_SWAGGER, String -> {
            clickInElement(apiDocumentationSwaggerLocator);

        });

        mapOfLinks.put(EXPLORE_RAHUL_CORSES, String -> {
            clickInElement(exploreCorsesLocator);

        });

        mapOfLinks.put(EXPLORE_SKILL_ASSESMENTS, String -> {
            clickInElement(exploreAssesmentsLocator);

        });

    }


    public void performTheAppropriateActionForRegistrationErrorMessages() {
        mapOfRegisterationErrorMessage.put(Email_ERROR_MESSAGE, registrationEnum ->
                extractTextContentOfInput(emailMessageLoactor));


        mapOfRegisterationErrorMessage.put(PASSWORD_MISMATCH_ERROR_MESSAGE, registrationEnum ->
                extractTextContentOfInput(passwordMessageLoactor));


        mapOfRegisterationErrorMessage.put(CONFIRM_PASSWORD_ERROR_MESSAGE, registrationEnum ->
                extractTextContentOfInput(confirmationPasswordMessageLoactor));


    }

    // Method useful to perform The appropriate action respective to the exact Link
    public void clickInTheLinkMap(RegistrationEnum registrationEnum) {
        {
            mapOfLinks.get(registrationEnum).accept(String.valueOf(registrationEnum));


        }
    }


    //Method useful to extract the error message from resgistration's form
    public String extractErrorMessageFromRegistrationForm(RegistrationEnum registrationEnum) {
        Function<Object, String> FunctionForErrorMessage = mapOfRegisterationErrorMessage.get(registrationEnum);
        return FunctionForErrorMessage.apply(registrationEnum);

    }


    //Method useful to register

    public void registerUser(RegistrationPojo registrationPojo) {
        fillInWebElement(emailForRegistration, registrationPojo.getEmail());
        fillInWebElement(passwordForRegistration, registrationPojo.getPassword());
        //fillInWebElement(confirmPassword, registrationPojo.getConfirmPassword());
        clickInElement(createAccountButtton);


    }
    //Method useful to access qign in

    public void acessLinks(RegistrationEnum resgistrationEnum) {

        clickInTheLinkMap(resgistrationEnum);
    }


}
