package com.aluracursos.LiterAlura.service.api;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class GutendexService {

    public String obtenerDatos(String url) {
        try {
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new RuntimeException(
                        "Error HTTP " + response.statusCode() + " al consumir Gutendex");
            }

            if (response.body() == null || response.body().isBlank()) {
                throw new RuntimeException("La respuesta de Gutendex está vacía");
            }

            return response.body();

        } catch (Exception e) {
            throw new RuntimeException("Error al consumir la API de Gutendex", e);
        }
    }
}
