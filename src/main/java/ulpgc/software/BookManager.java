package ulpgc.software;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.MalformedInputException;

public class BookManager {
    private static String API_BASE_URL = "http://localhost";

    public static void addBook(String t, int port) throws IOException, InterruptedException {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(String.format("%s:%d/book?title=%s", API_BASE_URL, port, t)))
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        HttpResponse<String> res = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );
        System.out.println(res.body());
    }
}
