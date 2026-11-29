/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Simuladores;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 *
 * @author Jaime
 */
public class CiudadesSonora {
    
    public static final String ESTADO = "Sonora";

    // nombre → {latitud, longitud}
    private static final Map<String, double[]> CIUDADES = new LinkedHashMap<>();

    static {
        CIUDADES.put("Agua Prieta", new double[]{31.327, -109.549});
        CIUDADES.put("Álamos", new double[]{27.027, -108.940});
        CIUDADES.put("Bahía de Kino", new double[]{28.822, -111.941});
        CIUDADES.put("Benjamín Hill", new double[]{30.170, -111.108});
        CIUDADES.put("Caborca", new double[]{30.716, -112.157});
        CIUDADES.put("Cananea", new double[]{30.987, -110.289});
        CIUDADES.put("Cd. Obregón", new double[]{27.486, -109.941});
        CIUDADES.put("Empalme", new double[]{27.962, -110.812});
        CIUDADES.put("Etchojoa", new double[]{26.911, -109.627});
        CIUDADES.put("Guaymas", new double[]{27.918, -110.899});
        CIUDADES.put("Hermosillo", new double[]{29.073, -110.956});
        CIUDADES.put("Huatabampo", new double[]{26.828, -109.642});
        CIUDADES.put("Magdalena de Kino", new double[]{30.628, -110.963});
        CIUDADES.put("Moctezuma", new double[]{29.802, -109.677});
        CIUDADES.put("Naco", new double[]{31.326, -109.948});
        CIUDADES.put("Navojoa", new double[]{27.081, -109.443});
        CIUDADES.put("Nogales", new double[]{31.308, -110.942});
        CIUDADES.put("Puerto Peñasco", new double[]{31.317, -113.537});
        CIUDADES.put("San Carlos", new double[]{27.957, -111.040});
        CIUDADES.put("San Luis Río Colorado", new double[]{32.456, -114.772});
        CIUDADES.put("Santa Ana", new double[]{30.540, -111.120});
        CIUDADES.put("Sonoyta", new double[]{31.862, -112.853});
        CIUDADES.put("Ures", new double[]{29.427, -110.388});
    }

    private CiudadesSonora() {
    }

    public static String[] nombres() {
        return CIUDADES.keySet().toArray(new String[0]);
    }

    // regresa {latitud, longitud} de la ciudad, o null si no está en el catálogo.
    public static double[] coordenadas(String ciudad) {
        return ciudad == null ? null : CIUDADES.get(ciudad.trim());
    }
}
