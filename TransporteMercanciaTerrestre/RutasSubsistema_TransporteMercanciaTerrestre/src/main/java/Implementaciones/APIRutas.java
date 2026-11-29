/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implementaciones;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

/**
 *
 * @author Jaime
 */
class APIRutas {
    
    private static final String URL_GEOCODIFICAR = "https://api.heigit.org/pelias/v1/search";
    private static final String URL_RUTAS = "https://api.heigit.org/openrouteservice/v2/directions/driving-car";

    private final HttpClient cliente = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    public String geocodificar(String lugar) {
        String apiKey = System.getenv("ORS_API_KEY");
        if (apiKey == null || apiKey.isBlank() || lugar == null) {
            return null;
        }
        String url = URL_GEOCODIFICAR
                + "?text=" + URLEncoder.encode(lugar, StandardCharsets.UTF_8)
                + "&size=1&boundary.country=MX";
        HttpRequest peticion = HttpRequest.newBuilder(URI.create(url))
                .timeout(Duration.ofSeconds(15))
                .header("Authorization", apiKey)
                .header("Accept", "application/json")
                .GET()
                .build();
        return enviar(peticion);
    }

    public String calcularRutas(String jsonPeticion) {
        String apiKey = System.getenv("ORS_API_KEY");
        if (apiKey == null || apiKey.isBlank() || jsonPeticion == null) {
            return null;
        }
        HttpRequest peticion = HttpRequest.newBuilder(URI.create(URL_RUTAS))
                .timeout(Duration.ofSeconds(20))
                .header("Authorization", apiKey)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonPeticion))
                .build();
        return enviar(peticion);
    }

    private String enviar(HttpRequest peticion) {
        try {
            HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());
            return respuesta.statusCode() == 200 ? respuesta.body() : null;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        } catch (Exception e) {
            return null;
        }
    }
}
