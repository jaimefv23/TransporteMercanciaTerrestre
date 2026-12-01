/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servidor;

import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Jaime
 */
    class RutasFake {
        
    private static final double FACTOR_CARRETERA_A = 1.25;
    private static final double FACTOR_CARRETERA_B = 1.50;
    private static final double VELOCIDAD_A_KMH = 80.0;
    private static final double VELOCIDAD_B_KMH = 75.0;

    private static final Pattern COORDENADA = Pattern.compile(
            "\\[\\s*(-?\\d+(?:\\.\\d+)?)\\s*,\\s*(-?\\d+(?:\\.\\d+)?)\\s*\\]");

    // nombre normalizado → {longitud, latitud} (mismo orden que usa OpenRouteService)
    private final Map<String, double[]> ciudades = new HashMap<>();

    RutasFake() {
        agregar("Agua Prieta", 31.327, -109.549);
        agregar("Alamos", 27.027, -108.940);
        agregar("Bahia de Kino", 28.822, -111.941);
        agregar("Benjamin Hill", 30.170, -111.108);
        agregar("Caborca", 30.716, -112.157);
        agregar("Cananea", 30.987, -110.289);
        agregar("Obregon", 27.486, -109.941);
        agregar("Empalme", 27.962, -110.812);
        agregar("Etchojoa", 26.911, -109.627);
        agregar("Guaymas", 27.918, -110.899);
        agregar("Hermosillo", 29.073, -110.956);
        agregar("Huatabampo", 26.828, -109.642);
        agregar("Magdalena de Kino", 30.628, -110.963);
        agregar("Moctezuma", 29.802, -109.677);
        agregar("Naco", 31.326, -109.948);
        agregar("Navojoa", 27.081, -109.443);
        agregar("Nogales", 31.308, -110.942);
        agregar("Puerto Penasco", 31.317, -113.537);
        agregar("San Carlos", 27.957, -111.040);
        agregar("San Luis Rio Colorado", 32.456, -114.772);
        agregar("Santa Ana", 30.540, -111.120);
        agregar("Sonoyta", 31.862, -112.853);
        agregar("Ures", 29.427, -110.388);
    }

    /** GET /pelias/v1/search?text=Navojoa, Sonora, México */
    void geocodificar(HttpExchange intercambio) throws IOException {
        if (!"GET".equalsIgnoreCase(intercambio.getRequestMethod())) {
            responder(intercambio, 405, "{\"error\":\"Método no permitido\"}");
            return;
        }
        String texto = parametro(intercambio.getRequestURI().getRawQuery(), "text");
        double[] coordenadas = buscarCiudad(texto);
        System.out.println("[RUTAS] Geocodificar '" + texto + "' -> " + (coordenadas == null ? "no encontrada" : "ok"));
        if (coordenadas == null) {
            responder(intercambio, 200, "{\"type\":\"FeatureCollection\",\"features\":[]}");
            return;
        }
        String json = String.format(Locale.US,
                "{\"type\":\"FeatureCollection\",\"features\":[{\"type\":\"Feature\","
                + "\"geometry\":{\"type\":\"Point\",\"coordinates\":[%.6f,%.6f]},"
                + "\"properties\":{\"label\":\"%s\"}}]}",
                coordenadas[0], coordenadas[1], texto.replace("\"", ""));
        responder(intercambio, 200, json);
    }

    /** POST /openrouteservice/v2/directions/driving-car con {"coordinates":[[lng,lat],[lng,lat]], ...} */
    void calcularRutas(HttpExchange intercambio) throws IOException {
        if (!"POST".equalsIgnoreCase(intercambio.getRequestMethod())) {
            responder(intercambio, 405, "{\"error\":\"Método no permitido\"}");
            return;
        }
        String cuerpo = new String(intercambio.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        List<double[]> puntos = new ArrayList<>();
        Matcher m = COORDENADA.matcher(cuerpo);
        while (m.find() && puntos.size() < 2) {
            puntos.add(new double[]{Double.parseDouble(m.group(1)), Double.parseDouble(m.group(2))});
        }
        if (puntos.size() < 2) {
            responder(intercambio, 400, "{\"error\":\"Se requieren coordenadas de origen y destino\"}");
            return;
        }
        double km = distanciaKm(puntos.get(0), puntos.get(1));
        StringBuilder json = new StringBuilder("{\"routes\":[");
        json.append(ruta(km * FACTOR_CARRETERA_A, VELOCIDAD_A_KMH));
        boolean conAlternativa = cuerpo.contains("alternative_routes");
        if (conAlternativa) {
            json.append(',').append(ruta(km * FACTOR_CARRETERA_B, VELOCIDAD_B_KMH));
        }
        json.append("]}");
        System.out.println(String.format(Locale.US, "[RUTAS] Calcular rutas: %.1f km en línea recta -> %d ruta(s)",
                km, conAlternativa ? 2 : 1));
        responder(intercambio, 200, json.toString());
    }

    private String ruta(double km, double velocidadKmh) {
        double metros = km * 1000.0;
        double segundos = km / velocidadKmh * 3600.0;
        return String.format(Locale.US, "{\"summary\":{\"distance\":%.1f,\"duration\":%.1f}}", metros, segundos);
    }

    private double[] buscarCiudad(String texto) {
        if (texto == null) {
            return null;
        }
        String nombre = normalizar(texto.split(",")[0]);
        nombre = nombre.replaceFirst("^(ciudad|cd\\.?)\\s+", "");
        return ciudades.get(nombre);
    }

    private void agregar(String nombre, double latitud, double longitud) {
        ciudades.put(normalizar(nombre), new double[]{longitud, latitud});
    }

    private String normalizar(String texto) {
        String sinAcentos = Normalizer.normalize(texto, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
        return sinAcentos.trim().toLowerCase(Locale.ROOT).replaceAll("\\s+", " ");
    }

    private String parametro(String query, String nombre) {
        if (query == null) {
            return null;
        }
        for (String par : query.split("&")) {
            int igual = par.indexOf('=');
            if (igual > 0 && par.substring(0, igual).equals(nombre)) {
                return URLDecoder.decode(par.substring(igual + 1), StandardCharsets.UTF_8);
            }
        }
        return null;
    }

    // distancia en km entre dos puntos {longitud, latitud} (fórmula de haversine)
    private double distanciaKm(double[] a, double[] b) {
        double dLat = Math.toRadians(b[1] - a[1]);
        double dLng = Math.toRadians(b[0] - a[0]);
        double h = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(a[1])) * Math.cos(Math.toRadians(b[1]))
                * Math.sin(dLng / 2) * Math.sin(dLng / 2);
        return 2 * 6371.0 * Math.asin(Math.sqrt(h));
    }

    static void responder(HttpExchange intercambio, int codigo, String cuerpo) throws IOException {
        byte[] bytes = cuerpo.getBytes(StandardCharsets.UTF_8);
        intercambio.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        intercambio.sendResponseHeaders(codigo, bytes.length == 0 ? -1 : bytes.length);
        if (bytes.length > 0) {
            try (OutputStream salida = intercambio.getResponseBody()) {
                salida.write(bytes);
            }
        }
        intercambio.close();
    }
}
