package ulpgc.software;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class BookManager {
    private static String API_BASE_URL = "http://localhost";

    public static void getBook(int id) throws IOException, InterruptedException {
        int port = BookServer.PORT;

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(String.format("%s:%d/book?id=%d", API_BASE_URL, port, id)))
                .GET()
                .build();

        HttpResponse<String> res = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );
    }

    public static void postBook(String t, String author) throws IOException, InterruptedException {
        int port = BookServer.PORT;

        String encodedTitle = URLEncoder.encode(t, StandardCharsets.UTF_8);
        String encodedAuthor = URLEncoder.encode(author, StandardCharsets.UTF_8);

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(String.format("%s:%d/book?title=%s&author=%s", API_BASE_URL, port, encodedTitle, encodedAuthor)))
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        HttpResponse<String> res = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );
    }

    public static void putBook(String t, String author, int id) throws IOException, InterruptedException {
        int port = BookServer.PORT;
        String encodedTitle = URLEncoder.encode(t, StandardCharsets.UTF_8);
        String encodedAuthor = URLEncoder.encode(author, StandardCharsets.UTF_8);

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(String.format("%s:%d/book?id=%d&title=%s&author=%s", API_BASE_URL, port, id, encodedTitle, encodedAuthor)))
                .PUT(HttpRequest.BodyPublishers.noBody())
                .build();

        HttpResponse<String> res = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );
    }
}
