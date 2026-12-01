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
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Jaime
 * API externa de rutas: OpenRouteService.
 * Si existe la key usa el servicio real.
 * si no, usa la API Fake (http://localhost:8085)
 */
    class APIRutas {
        
    private static final Logger LOG = Logger.getLogger(APIRutas.class.getName());    
    
    private static final String URL_REAL = "https://api.heigit.org";
    private static final String URL_FAKE = "http://localhost:8085";
    private static final String RUTA_GEOCODIFICAR = "/pelias/v1/search";
    private static final String RUTA_RUTAS = "/openrouteservice/v2/directions/driving-car";

    private final HttpClient cliente = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();
    private final String apiKey;
    private final String urlBase;

    APIRutas() {
        String llave = System.getenv("ORS_API_KEY");
        boolean hayLlave = llave != null && !llave.isBlank();
        this.apiKey = hayLlave ? llave : "fake";
        String url = System.getenv("RUTAS_API_URL");
        this.urlBase = (url != null && !url.isBlank()) ? url.trim() : (hayLlave ? URL_REAL : URL_FAKE);
        LOG.info("Servicio de rutas: " + (hayLlave ? "OpenRouteService real" : "API Fake") + " en " + urlBase);
    }

    public String geocodificar(String lugar) {
        if (lugar == null) {
            return null;
        }
        String url = urlBase + RUTA_GEOCODIFICAR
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
        if (jsonPeticion == null) {
            return null;
        }
        HttpRequest peticion = HttpRequest.newBuilder(URI.create(urlBase + RUTA_RUTAS))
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
            if (respuesta.statusCode() == 200) {
                return respuesta.body();
            }
            LOG.warning("El servicio de rutas respondió " + respuesta.statusCode() + " en " + peticion.uri().getPath());
            return null;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        } catch (Exception e) {
            LOG.log(Level.WARNING, "No se pudo conectar con el servicio de rutas en " + urlBase
                    + " (¿está corriendo la API Fake?)", e);
            return null;
        }
    }
}
