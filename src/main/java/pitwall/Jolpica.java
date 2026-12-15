package pitwall;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/** Only called from the background loader. One request at a time, with a pause. */
public final class Jolpica {
    private static final String BASE = "https://api.jolpi.ca/ergast/f1/";
    private final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(8))
            .followRedirects(HttpClient.Redirect.NORMAL).build();
    private long retryAt = 0;

    public synchronized String get(String path) throws IOException, InterruptedException {
        if (System.currentTimeMillis() < retryAt) {
            throw new IOException("Jolpica is rate limiting requests. Please wait before retrying.");
        }
        Thread.sleep(400);
        var request = HttpRequest.newBuilder(URI.create(BASE + path))
                .timeout(Duration.ofSeconds(15))
                .header("User-Agent", "Pitwall/1.0 (non-commercial student project)")
                .GET().build();
        var response = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() == 429) {
            long seconds = response.headers().firstValueAsLong("Retry-After").orElse(60);
            retryAt = System.currentTimeMillis() + 1000 * seconds;
            throw new IOException("Too many requests. Retry in " + seconds + " seconds.");
        }
        if (response.statusCode() != 200) {
            throw new IOException("Jolpica returned HTTP " + response.statusCode() + ".");
        }
        return response.body();
    }
}
