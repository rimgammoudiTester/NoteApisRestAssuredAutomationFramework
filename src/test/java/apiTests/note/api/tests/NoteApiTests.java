package apiTests.note.api.tests;

import eventHubApiPages.noteApis.NoteApis;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.assertj.core.api.Assertions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static configUtility.jsonReader.JsonReader.readJson;
import static configUtility.propertyReader.PropertyReader.getPropertyFromConfigFile;
import static utility.constants.apiConstants.ApiConstants.*;
import static utility.constants.apiConstants.NotesConstants.*;
import static utility.constants.apiConstants.NotesConstants.HOME;
import static utility.constants.apiConstants.NotesConstants.PERSONAL;
import static utility.constants.apiConstants.NotesConstants.WORK;

public class NoteApiTests extends NoteApis {


    private final String NOTE_JSON_PATH = "src/main/models/note.json";
    Map<String, Object> noteMap = new HashMap<>();

    static String noteId;


    @DataProvider
    public static Object[][] getCategoryEnums() {
        return new Object[][]{

                {HOME},
                {WORK},
                {PERSONAL}


        };
    }

    @DataProvider
    public static Object[][] getWrongTitleLength() {
        return new Object[][]{

                {WRONG_TITLE_LENGTH_FIRST_LENGTH},
                {WRONG_TITLE_LENGTH_SECOND_LENGTH}

        };
    }

    @DataProvider
    public static Object[][] getTheNotesApiMethodNeededToSend() {
        return new Object[][]{

                {},
                {},
                {},


        };
    }

    @DataProvider
    public static Object[][] getRequiredErrorMessagesForNoteCreationRequiredValues() {
        return new Object[][]{};
    }

    @DataProvider
    public static Object[][] getNoteStatus() {
        return new Object[][]{};
    }

    @BeforeMethod
    public void intializeDataEachTimeForBeforeExecutingTestMethod() {

        noteMap = readJson(NOTE_JSON_PATH);


    }

    /*@AfterMethod
    public void cleanTheDataEachTimeAfterExecutingTest() {
        Response res;
        res = deleteNotes(getPropertyFromConfigFile(NOTE_JSON_PATH), );
        Assertions.assertThat(res.getStatusCode()).isEqualTo(SUCCESS_CODE);

    }*/

    @Test()
    public void createNoteWithCorrectData() {
        boolean createNoteSuccessResponseProperty;
        Response res;
        String noteTitle;
        String notedDescription;
        String noteCategory;
        String noteId;
        res = createNotes(getPropertyFromConfigFile(NOTE_COMMUN_ENDPOINT), noteMap);
        createNoteSuccessResponseProperty = res.path(SUCCESS_PROPERTY);
        JsonPath noteResponseJsonPath = res.jsonPath();
        noteTitle = noteResponseJsonPath.getString(NOTES_Data_Object + "." + NOTES_TITLE);
        notedDescription = noteResponseJsonPath.getString(NOTES_Data_Object + "." + NOTES_DESCRIPTION);
        noteCategory = noteResponseJsonPath.getString(NOTES_Data_Object + "." + NOTES_CATEGORY);
        noteId = noteResponseJsonPath.getString(NOTES_Data_Object + "." + NOTES_ID);
        Assertions.assertThat(res.getStatusCode()).isEqualTo(SUCCESS_CODE);
        Assertions.assertThat(createNoteSuccessResponseProperty).isTrue().isNotNull();
        Assertions.assertThat(noteTitle).isEqualTo(noteMap.get(NOTES_TITLE)).isNotBlank();
        Assertions.assertThat(notedDescription).isEqualTo(noteMap.get(NOTES_DESCRIPTION)).isNotBlank();
        Assertions.assertThat(noteCategory).isEqualTo(noteMap.get(NOTES_CATEGORY));
        Assertions.assertThat(noteId).isNotNull();
        

    }


    @Test(dataProvider = "getCategoryEnums")
    public void createNoteWithMultipleCategoryTypes(String categoryType) {

        boolean createNoteSuccessResponseProperty;
        Response res;
        noteMap.replace(NOTES_CATEGORY, categoryType);
        res = createNotes(getPropertyFromConfigFile(NOTE_COMMUN_ENDPOINT), noteMap);
        createNoteSuccessResponseProperty = res.path(SUCCESS_PROPERTY);
        JsonPath noteResponseJsonPath = res.jsonPath();
        Assertions.assertThat(createNoteSuccessResponseProperty).isTrue().isNotNull();
        noteResponseJsonPath.getList("data");
        Assertions.assertThat(noteResponseJsonPath.getString(NOTES_CATEGORY)).isEqualTo(noteMap.get(NOTES_CATEGORY));


    }

    @Test(dataProvider = "getWrongTitleLength")
    public void createNoteWithWrongTitleLength(String title) {
        boolean createNoteSuccessResponseProperty;
        Response res;
        noteMap.replace(NOTES_TITLE, title);
        res = createNotes(getPropertyFromConfigFile(NOTE_COMMUN_ENDPOINT), noteMap);
        createNoteSuccessResponseProperty = res.path(SUCCESS_PROPERTY);
        JsonPath noteResponseJsonPath = res.jsonPath();
        Assertions.assertThat(res.getStatusCode()).isEqualTo(BAD_REQUEST_CODE);
        Assertions.assertThat(createNoteSuccessResponseProperty).isFalse().isNotNull();
        noteResponseJsonPath.getList("data");

    }

    @Test(dataProvider = "getTheNotesApiMethodNeededToSend")
    public void verifyThatTheNotesApiReturnUnauthorizedWithoutUserToken() {


    }

    @Test(dataProvider = "getRequiredErrorMessagesForNoteCreationRequiredValues")
    public void verifyThatTheNoteCreatedWithoutRequiredValuesReturnErrors() {

        boolean createNoteSuccessResponseProperty;
        Response res;
        noteMap.replace(NOTES_TITLE, null);
        noteMap.replace(NOTES_DESCRIPTION, null);
        noteMap.replace(NOTES_CATEGORY, null);
        res = createNotes(getPropertyFromConfigFile(NOTE_COMMUN_ENDPOINT), noteMap);
        createNoteSuccessResponseProperty = res.path(SUCCESS_PROPERTY);
        Assertions.assertThat(res.getStatusCode()).isEqualTo(BAD_REQUEST_CODE);
        Assertions.assertThat(createNoteSuccessResponseProperty).isFalse().isNotNull();


    }

    @Test()
    public void extractAllNotes() {


    }

    @Test()
    public void extractNoteByItsId() {


    }


    @Test()
    public void extractNoteByExistentId() {


    }

    @Test()
    public void updateNoteByExistentId() {


    }

    @Test()
    public void updateNoteWithCorrectedData() {


    }

    @Test()
    public void verifyThatTheUpdateNoteReturnErrorWithMissingRequiredFields() {


    }

    @Test(dataProvider = "getNoteStatus")
    public void updateNoteWithStatus() {


    }


    @Test(dataProvider = "getCategoryEnums")
    public void updatenotewithdiffrentpossiblevalueofcategories() {


    }

    @Test()
    public void updateNoteWithIncorrectValues() {


    }

    @Test(dataProvider = "getNoteStatus")
    public void updateTheCompleteStatusOfTheNote() {


    }

    @Test()
    public void updateTheCompleteStatusOfTheNoteWithWrongId() {


    }

    @Test()
    public void verifyThatTheUpdateCompleteStatusOfTheNoteReturnErrorWithMissingRequiredFields() {


    }

    @Test()
    public void verifyThatTheNoteIsSuccesfullyDeletedWithCorrectId() {


    }

    @Test()
    public void verifyThatTheDeleteNoteApiReturnErrorWithInexistantId() {


    }

    @Test()
    public void verifyThatTheDeleteNoteApiReturnErrorWithMissingId() {


    }


}
