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
public class SubsistemaRutas implements ISubsistemaRutas {

    private final GestorRutas gestorRutas;

    public SubsistemaRutas() {
        this.gestorRutas = new GestorRutas();
    }
    
    @Override
    public List<RutaDTOInfraestructura> consultarRutas(RutaDTOInfraestructura ruta) {
        return gestorRutas.consultarRutas(ruta);

    }

    @Override
    public RutaDTOInfraestructura obtenerRuta(RutaDTOInfraestructura ruta) {
        return gestorRutas.obtenerRuta(ruta);
    }
    
}
