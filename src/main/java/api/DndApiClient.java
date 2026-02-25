package api;
//13
import com.google.gson.Gson;
import kong.unirest.HttpResponse;
import kong.unirest.Unirest;

public class DndApiClient {

    private static final String BASE_URL = "https://www.dnd5eapi.co/api";
    private final Gson gson = new Gson();
    //T обобщенный метод
    public <T> T get(String endpoint, Class<T> type) {

        HttpResponse<String> response = Unirest
                .get(BASE_URL + endpoint)
                .asString();

        if (response.getStatus() != 200) {
            throw new RuntimeException(
                    "HTTP " + response.getStatus() + " for " + endpoint
            );
        }

        return gson.fromJson(response.getBody(), type);
    }
}