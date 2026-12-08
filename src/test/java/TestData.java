import config.Config;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class TestData {
    public static void reset() {
        try {
            HttpClient.newHttpClient().send(
                HttpRequest.newBuilder(
                    URI.create(Config.baseURL + "/api/reset")).POST(HttpRequest.BodyPublishers.noBody()).build(),
                    HttpResponse.BodyHandlers.discarding());
        } catch (Exception e) {
            throw new RuntimeException("Could not reset test data", e);
        }
    }
}
