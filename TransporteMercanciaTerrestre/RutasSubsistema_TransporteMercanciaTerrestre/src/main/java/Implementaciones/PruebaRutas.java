/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implementaciones;

import DTOSInfraestructura.RutaDTOInfraestructura;
import Interfaces.ISubsistemaRutas;
import java.util.List;

/**
 *
 * @author Jaime
 */
public class PruebaRutas {
    
     public static void main(String[] args) {
        System.out.println("¿Hay llave? " + (System.getenv("ORS_API_KEY") != null));
        ISubsistemaRutas rutas = new SubsistemaRutas();
        probar(rutas, "Navojoa", "Huatabampo");      // menos de 100 km: puede traer A y B
        probar(rutas, "Cd. Obregón", "Hermosillo");   // más de 100 km: solo A
    }

    private static void probar(ISubsistemaRutas rutas, String origen, String destino) {
        System.out.println("\n" + origen + " → " + destino);
        RutaDTOInfraestructura peticion = new RutaDTOInfraestructura(origen, destino, null, 0, null);
        try {
            List<RutaDTOInfraestructura> encontradas = rutas.consultarRutas(peticion);
            for (RutaDTOInfraestructura r : encontradas) {
                System.out.println("  Ruta " + r.getNombre() + ": " + r.getDistanciaKm() + " km, " + r.getTiempoEstimado());
            }
        } catch (RuntimeException e) {
            System.out.println("  Error en consultarRutas: " + e.getMessage());
            return;
        }
        peticion.setNombre("B");
        RutaDTOInfraestructura b = rutas.obtenerRuta(peticion);
        System.out.println("  obtenerRuta(\"B\"): " + (b == null ? "null (no hubo ruta B)" : b.getDistanciaKm() + " km"));
    }
}
