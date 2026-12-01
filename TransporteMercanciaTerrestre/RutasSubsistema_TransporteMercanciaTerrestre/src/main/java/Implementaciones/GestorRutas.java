/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implementaciones;

import DTOSInfraestructura.RutaDTOInfraestructura;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Jaime
 */
    class GestorRutas {
    
     private static final Logger LOG = Logger.getLogger(GestorRutas.class.getName());    
     
    private static final String[] NOMBRES = {"A", "B"};
    // OpenRouteService solo calcula rutas alternativas en trayectos de hasta 100 km;
    // en línea recta usamos 75 km para dejar margen (por carretera siempre es más)
    private static final double MAX_KM_ALTERNATIVAS = 75.0;
    private static final Pattern COORDENADAS = Pattern.compile(
            "\"coordinates\"\\s*:\\s*\\[\\s*(-?\\d+(?:\\.\\d+)?)\\s*,\\s*(-?\\d+(?:\\.\\d+)?)");
    private static final Pattern RESUMEN = Pattern.compile("\"summary\"\\s*:\\s*\\{([^}]*)\\}");
    private static final Pattern DISTANCIA = Pattern.compile("\"distance\"\\s*:\\s*(\\d+(?:\\.\\d+)?)");
    private static final Pattern DURACION = Pattern.compile("\"duration\"\\s*:\\s*(\\d+(?:\\.\\d+)?)");

    private final APIRutas apiRutas;

    public GestorRutas() {
        this.apiRutas = new APIRutas();
    }

    public List<RutaDTOInfraestructura> consultarRutas(RutaDTOInfraestructura ruta) {
        if (ruta == null || vacio(ruta.getOrigen()) || vacio(ruta.getDestino())) {
            throw new IllegalArgumentException("Origen y destino requeridos");
        }
        LOG.info("Consultando rutas: " + ruta.getOrigen() + " -> " + ruta.getDestino());
        double[] coordOrigen = obtenerCoordenadas(ruta.getOrigen());
        double[] coordDestino = obtenerCoordenadas(ruta.getDestino());
        if (coordOrigen == null || coordDestino == null) {
            LOG.warning("No se pudo ubicar " + (coordOrigen == null ? ruta.getOrigen() : ruta.getDestino()));
            throw new IllegalStateException("No se pudo ubicar la ciudad de origen o de destino");
        }
        String jsonPeticion = convertirAJSON(coordOrigen, coordDestino);
        String jsonRespuesta = apiRutas.calcularRutas(jsonPeticion);
        List<RutaDTOInfraestructura> rutas = jsonRespuesta == null ? new ArrayList<>() : convertirDesdeJSON(jsonRespuesta);
        if (rutas.isEmpty()) {
            LOG.warning("El servicio no regresó rutas para " + ruta.getOrigen() + " -> " + ruta.getDestino());
            throw new IllegalStateException("No se encontraron rutas");
        }
        LOG.info(String.format(Locale.US, "%d ruta(s) calculada(s) (%.1f km en línea recta)",
                rutas.size(), distanciaEnLineaRecta(coordOrigen, coordDestino)));
        for (RutaDTOInfraestructura r : rutas) {
            r.setOrigen(ruta.getOrigen());
            r.setDestino(ruta.getDestino());
        }
        return rutas;
    }

    public RutaDTOInfraestructura obtenerRuta(RutaDTOInfraestructura ruta) {
        if (ruta == null || vacio(ruta.getOrigen()) || vacio(ruta.getDestino()) || vacio(ruta.getNombre())) {
            return null;
        }
        double[] coordOrigen = obtenerCoordenadas(ruta.getOrigen());
        double[] coordDestino = obtenerCoordenadas(ruta.getDestino());
        if (coordOrigen == null || coordDestino == null) {
            return null;
        }
        String jsonPeticion = convertirAJSON(coordOrigen, coordDestino);
        String jsonRespuesta = apiRutas.calcularRutas(jsonPeticion);
        List<RutaDTOInfraestructura> rutas = jsonRespuesta == null ? new ArrayList<>() : convertirDesdeJSON(jsonRespuesta);
        RutaDTOInfraestructura encontrada = buscarPorNombre(rutas, ruta.getNombre());
        if (encontrada == null) {
            return null;
        }
        encontrada.setOrigen(ruta.getOrigen());
        encontrada.setDestino(ruta.getDestino());
        return encontrada;
    }

    /**
     * Le pide a la API las coordenadas de la ciudad y regresa {longitud, latitud},
     * o null si la API no la encontró. OpenRouteService las regresa en
     * features[0].geometry.coordinates como [longitud, latitud].
     */
    private double[] obtenerCoordenadas(String ciudad) {
        String lugar = ciudad.trim().replaceFirst("(?i)^cd\\.?\\s+", "Ciudad ") + ", Sonora, México";
        String jsonLugar = apiRutas.geocodificar(lugar);
        if (jsonLugar == null) {
            return null;
        }
        int inicio = jsonLugar.indexOf("\"features\"");
        if (inicio < 0) {
            return null;
        }
        Matcher m = COORDENADAS.matcher(jsonLugar.substring(inicio));
        if (!m.find()) {
            return null;
        }
        return new double[]{Double.parseDouble(m.group(1)), Double.parseDouble(m.group(2))};
    }

    /**
     * Arma el JSON de OpenRouteService (POST /v2/directions/driving-car):
     * {"coordinates":[[lng,lat],[lng,lat]],"instructions":false,"geometry":false,"language":"es"}
     * Si las ciudades están cerca, agrega "alternative_routes" para pedir también la Ruta B.
     */
    private String convertirAJSON(double[] coordOrigen, double[] coordDestino) {
        String json = String.format(Locale.US,
                "{\"coordinates\":[[%.6f,%.6f],[%.6f,%.6f]],\"instructions\":false,\"geometry\":false,\"language\":\"es\"",
                coordOrigen[0], coordOrigen[1], coordDestino[0], coordDestino[1]);
        if (distanciaEnLineaRecta(coordOrigen, coordDestino) <= MAX_KM_ALTERNATIVAS) {
            json += ",\"alternative_routes\":{\"target_count\":2,\"share_factor\":0.6,\"weight_factor\":1.4}";
        }
        return json + "}";
    }

    /**
     * Lee de la respuesta cada routes[].summary.distance (metros) y routes[].summary.duration
     * (segundos) y toma máximo 2 rutas.
     */
    private List<RutaDTOInfraestructura> convertirDesdeJSON(String json) {
        List<RutaDTOInfraestructura> rutas = new ArrayList<>();
        Matcher resumenes = RESUMEN.matcher(json);
        int i = 0;
        while (i < NOMBRES.length && resumenes.find()) {
            Matcher distancia = DISTANCIA.matcher(resumenes.group(1));
            Matcher duracion = DURACION.matcher(resumenes.group(1));
            if (!distancia.find() || !duracion.find()) {
                continue;
            }
            double km = Math.round(Double.parseDouble(distancia.group(1)) / 100.0) / 10.0;
            double horas = Double.parseDouble(duracion.group(1)) / 3600.0;
            String tiempo = String.format(Locale.US, "%.1f Hrs", horas);
            rutas.add(new RutaDTOInfraestructura(null, null, NOMBRES[i], km, tiempo));
            i++;
        }
        return rutas;
    }

    private RutaDTOInfraestructura buscarPorNombre(List<RutaDTOInfraestructura> rutas, String nombre) {
        for (RutaDTOInfraestructura r : rutas) {
            if (r.getNombre().equalsIgnoreCase(nombre.trim())) {
                return r;
            }
        }
        return null;
    }

    // distancia aproximada en km entre dos coordenadas {longitud, latitud} (fórmula de haversine)
    private double distanciaEnLineaRecta(double[] a, double[] b) {
        double radioTierraKm = 6371.0;
        double dLat = Math.toRadians(b[1] - a[1]);
        double dLng = Math.toRadians(b[0] - a[0]);
        double h = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(a[1])) * Math.cos(Math.toRadians(b[1])) * Math.sin(dLng / 2) * Math.sin(dLng / 2);
        return 2 * radioTierraKm * Math.asin(Math.sqrt(h));
    }

    private boolean vacio(String texto) {
        return texto == null || texto.isBlank();
    }
}
