package utility.keyUtilities;

import org.apache.commons.lang3.RandomStringUtils;

import java.util.HashMap;
import java.util.Map;

import static utility.constants.apiConstants.login.constants.LoginConstants.USER_EMAIL;
import static utility.constants.apiConstants.login.constants.LoginConstants.USER_PASSWORD;

public class GenerateFakeEmailsUtility {

    /**
     * @Author Rim Gammoudi
     **/


    private static final String EMAIL_CARACTER = "AMlOHPQSRTuiertyFnsqwxcazerty";
    private static final String NUMBER_CARACTER_PASSWORD = "1236547890";
    private static final String SPECIAL_CARACTER_PASSWORD = "@!%&$£#_";
    private static final String UPPER_CASE_CARACTER_PASSWORD = "@!%&$£#_";


    public static Map<String, Object> generateFakeUsers() {
        Map<String, Object> fakeUsersMap = new HashMap<>();
        fakeUsersMap.put(USER_EMAIL, RandomStringUtils.secure().next(4, EMAIL_CARACTER) + "@gmail.com");
        fakeUsersMap.put(USER_PASSWORD, RandomStringUtils.secure().next(4, UPPER_CASE_CARACTER_PASSWORD) + RandomStringUtils.secure().next(4, NUMBER_CARACTER_PASSWORD) + RandomStringUtils.secure().next(4, SPECIAL_CARACTER_PASSWORD));

        return fakeUsersMap;
    }


}
