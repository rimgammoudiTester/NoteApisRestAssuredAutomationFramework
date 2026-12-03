package eventHubApiPages.noteApis;

import genericApiKeywords.GenericApiKeyWords;
import io.restassured.response.Response;

import java.util.Map;

public class NoteApis extends GenericApiKeyWords {

    public Response getNotesList(String notesEndpoint, Map<String, Object> bookingQuery) {
        return extractObjectByQueryParam(bookingQuery, notesEndpoint);
    }

    public Response createNotes(String notesEndpoint, Object notesPayload) {
        return createObject(notesPayload, notesEndpoint);
    }

    public Response extractNotesByPathParameter(String notesEndpoint, String pathParameterName, Object pathParameter) {
        return extractObjectByPathParameter(pathParameterName, pathParameter, notesEndpoint);
    }

    public Response deleteNotes(String notesEndpoint, String pathParameterName, Object pathParameter) {
        return deleteObjectByPathParameter(pathParameterName, pathParameter, notesEndpoint);
    }

    public Response getBooking(String notesEndpoint) {
        return extractObject(notesEndpoint);
    }
}
