/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import DTOSInfraestructura.RutaDTOInfraestructura;
import java.util.List;

/**
 *
 * @author Jaime
 */
public interface ISubsistemaRutas {
    
     /**
     * regresa las rutas (máximo 2: "A" y "B") entre el origen y el destino
     * lanza excepción si faltan datos, si no se encontró alguna ciudad o si la API no regresó rutas
     */
    
    public abstract List<RutaDTOInfraestructura> consultarRutas(RutaDTOInfraestructura ruta);

     /**
     * regresa la ruta con el nombre indicado ("A" o "B"), o null si no se encontró
     */
    
    public abstract RutaDTOInfraestructura obtenerRuta(RutaDTOInfraestructura ruta);

}
