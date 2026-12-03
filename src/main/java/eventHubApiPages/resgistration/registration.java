package eventHubApiPages.resgistration;
import genericApiKeywords.GenericApiKeyWords;
import io.restassured.response.Response;

public class registration extends GenericApiKeyWords {

    public Response registerUser(String eventsEndpoint, Object eventsPayload) {
        return createObject(eventsPayload, eventsEndpoint);
    }
}
