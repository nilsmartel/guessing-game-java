package de.nilsmartel.client;

import de.nilsmartel.model.GuessResponse;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class GuessANumberClient {
    // URL of rest endpoint
    final private String URL = "https://guess-a-number.azurewebsites.net/hack/";

    public GuessResponse guess(int number) throws IOException, InterruptedException {
        final URI uri = URI.create(URL + number);
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(uri)
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return GuessResponse.fromString(response.body());
    }
}
