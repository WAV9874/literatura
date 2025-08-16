package com.alura.literatura.http;

import com.alura.literatura.dto.GutendexResponse;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class GutendexClient {

    // Seguir redirecciones y definir timeout de conexión
    private final HttpClient http = HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.NORMAL)
            .connectTimeout(Duration.ofSeconds(15))
            .build();

    private final ObjectMapper mapper = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    public GutendexResponse searchBooks(String title) {
        try {
            String q = URLEncoder.encode(title, StandardCharsets.UTF_8);
            // Importante: incluir la barra antes del ? para evitar 301
            URI uri = URI.create("https://gutendex.com/books/?search=" + q);

            HttpRequest req = HttpRequest.newBuilder(uri)
                    .timeout(Duration.ofSeconds(20))
                    .header("Accept", "application/json")
                    .header("User-Agent", "Literalura/1.0")
                    .GET()
                    .build();

            HttpResponse<String> res = http.send(req, HttpResponse.BodyHandlers.ofString());

            if (res.statusCode() >= 300) {
                throw new RuntimeException("HTTP " + res.statusCode() + " - " + res.body());
            }

            return mapper.readValue(res.body(), GutendexResponse.class);

        } catch (Exception e) {
            throw new RuntimeException("Error consultando Gutendex: " + e.getMessage(), e);
        }
    }
}
