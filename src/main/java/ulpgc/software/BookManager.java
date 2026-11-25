package ulpgc.software;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.MalformedInputException;
import java.nio.charset.StandardCharsets;

public class BookManager {
    private static String API_BASE_URL = "http://localhost";

    public static void getBook(int id, int port) throws IOException, InterruptedException {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(String.format("%s:%d/book?id=%d", API_BASE_URL, port, id)))
                .GET()
                .build();

        HttpResponse<String> res = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );
        System.out.println(res.body());
    }

    public static void postBook(String t, int port) throws IOException, InterruptedException {
        String encodedTitle = URLEncoder.encode(t, StandardCharsets.UTF_8);
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(String.format("%s:%d/book?title=%s", API_BASE_URL, port, encodedTitle)))
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        HttpResponse<String> res = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );
        System.out.println(res.body());
    }

    public static void putBook(String t, int id, int port) throws IOException, InterruptedException {
        String encodedTitle = URLEncoder.encode(t, StandardCharsets.UTF_8);
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(String.format("%s:%d/book?id=%d&title=%s", API_BASE_URL, port, id, encodedTitle)))
                .PUT(HttpRequest.BodyPublishers.noBody())
                .build();

        HttpResponse<String> res = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );
        System.out.println(res.body());
    }

}
