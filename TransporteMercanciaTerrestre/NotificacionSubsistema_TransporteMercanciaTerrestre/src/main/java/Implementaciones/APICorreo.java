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

/**
 *
 * @author Jaime
 * API externa de correo: Twilio SendGrid Mail Send 
 * la llave se lee de la variable de entorno SENDGRID_API_KEY
 * regresa true si SendGrid responde 202 (correo aceptado) y false en cualquier otro caso
 */
public class APICorreo {
    
    private static final String URL = "https://api.sendgrid.com/v3/mail/send";

    private final HttpClient cliente = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    public boolean enviarCorreo(String jsonCorreo) {
        String apiKey = System.getenv("SENDGRID_API_KEY");
        if (apiKey == null || apiKey.isBlank() || jsonCorreo == null) {
            return false;
        }
        try {
            HttpRequest peticion = HttpRequest.newBuilder(URI.create(URL))
                    .timeout(Duration.ofSeconds(15))
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonCorreo))
                    .build();
            HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());
            System.out.println("Código: " + respuesta.statusCode());
            System.out.println("Message-Id: " + respuesta.headers().firstValue("X-Message-Id").orElse("ninguno"));
            System.out.println("Respuesta: " + respuesta.body());
            return respuesta.statusCode() == 202;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        } catch (Exception e) {
            return false;
        }
    }
}
