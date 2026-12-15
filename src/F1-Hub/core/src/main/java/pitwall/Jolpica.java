package pitwall;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

/** Shared HTTPS transport. Invoke on a background thread on both platforms. */
public final class Jolpica {
    private static final String BASE = "https://api.jolpi.ca/ergast/f1/";
    private long retryAt = 0;

    public synchronized String get(String path) throws IOException, InterruptedException {
        if (System.currentTimeMillis() < retryAt) {
            throw new IOException("Jolpica is rate limiting requests. Please wait before retrying.");
        }
        Thread.sleep(400);
        HttpsURLConnection connection = (HttpsURLConnection) new URL(BASE + path).openConnection();
        connection.setConnectTimeout(8000);
        connection.setReadTimeout(15000);
        connection.setRequestProperty("User-Agent", "Pitwall/1.0 (non-commercial student project)");
        try {
            int status = connection.getResponseCode();
            if (status == 429) {
                long seconds = Math.max(1, connection.getHeaderFieldInt("Retry-After", 60));
                retryAt = System.currentTimeMillis() + 1000L * seconds;
                throw new IOException("Too many requests. Retry in " + seconds + " seconds.");
            }
            if (status != 200) throw new IOException("Jolpica returned HTTP " + status + ".");
            try (InputStream input = connection.getInputStream();
                 ByteArrayOutputStream output = new ByteArrayOutputStream()) {
                byte[] chunk = new byte[8192];
                int count;
                while ((count = input.read(chunk)) != -1) {
                    if (output.size() + count > 4000000) throw new IOException("Response too large.");
                    output.write(chunk, 0, count);
                }
                return output.toString("UTF-8");
            }
        } finally {
            connection.disconnect();
        }
    }
}
