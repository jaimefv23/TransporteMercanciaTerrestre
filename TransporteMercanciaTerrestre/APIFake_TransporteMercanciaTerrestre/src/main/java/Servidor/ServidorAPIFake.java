/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servidor;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;

/**
 *
 * @author Jaime
 */
public class ServidorAPIFake {
    private static final int PUERTO_POR_DEFECTO = 8085;

    public static void main(String[] args) throws IOException {
        int puerto = leerPuerto();
        HttpServer servidor = HttpServer.create(new InetSocketAddress("localhost", puerto), 0);

        RutasFake rutas = new RutasFake();
        servidor.createContext("/pelias/v1/search", rutas::geocodificar);
        servidor.createContext("/openrouteservice/v2/directions/driving-car", rutas::calcularRutas);
        servidor.createContext("/v3/mail/send", new CorreoFake()::enviarCorreo);

        servidor.start();
        System.out.println("API Fake escuchando en http://localhost:" + puerto);
        System.out.println("  GET  /pelias/v1/search?text=Navojoa");
        System.out.println("  POST /openrouteservice/v2/directions/driving-car");
        System.out.println("  POST /v3/mail/send");
        System.out.println("Deja esta ventana abierta mientras usas el sistema.");
    }

    private static int leerPuerto() {
        String valor = System.getenv("APIFAKE_PUERTO");
        try {
            return valor == null || valor.isBlank() ? PUERTO_POR_DEFECTO : Integer.parseInt(valor.trim());
        } catch (NumberFormatException e) {
            return PUERTO_POR_DEFECTO;
        }
    }
}
