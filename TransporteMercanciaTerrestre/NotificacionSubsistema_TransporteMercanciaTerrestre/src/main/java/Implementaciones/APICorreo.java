/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implementaciones;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Jaime
 * API externa de correo: SendGrid 
 * Si existe la key usa el servicio real
 * si no, usa la API Fake (http://localhost:8085), que imprime el correo en su consola.
 * La URL base se puede cambiar con la variable de entorno CORREO_API_URL.
 */
    class APICorreo {
        
    private static final Logger LOG = Logger.getLogger(APICorreo.class.getName());
    
    private static final String URL_REAL = "https://api.sendgrid.com";
    private static final String URL_FAKE = "http://localhost:8085";
    private static final String RUTA_ENVIAR = "/v3/mail/send";

    private final HttpClient cliente = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();
    private final String apiKey;
    private final String urlBase;

    public APICorreo() {
        String llave = System.getenv("SENDGRID_API_KEY");
        boolean hayLlave = llave != null && !llave.isBlank();
        this.apiKey = hayLlave ? llave : "fake";
        String url = System.getenv("CORREO_API_URL");
        this.urlBase = (url != null && !url.isBlank()) ? url.trim() : (hayLlave ? URL_REAL : URL_FAKE);
        LOG.info("Servicio de correo: " + (hayLlave ? "SendGrid real" : "API Fake") + " en " + urlBase);
    }

    public boolean enviarCorreo(String jsonCorreo) {
        if (jsonCorreo == null) {
            return false;
        }
        try {
            HttpRequest peticion = HttpRequest.newBuilder(URI.create(urlBase + RUTA_ENVIAR))
                    .timeout(Duration.ofSeconds(15))
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonCorreo))
                    .build();
             HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());
            if (respuesta.statusCode() == 202) {
                LOG.info("Correo aceptado por el servicio (202)");
                return true;
            }
            LOG.warning("El servicio de correo respondió " + respuesta.statusCode() + ": " + respuesta.body());
            return false;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        } catch (Exception e) {
            LOG.log(Level.WARNING, "No se pudo conectar con el servicio de correo en " + urlBase
                    + " (¿está corriendo la API Fake?)", e);
            return false;
        }
    }    
}
