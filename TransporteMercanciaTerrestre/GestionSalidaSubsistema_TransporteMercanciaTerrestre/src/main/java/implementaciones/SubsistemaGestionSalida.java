/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;

import DTOS.AsignacionOrdenDTO;
import DTOS.CambioAsignacionDTO;
import DTOS.OperadorDTO;
import DTOS.OrdenTransporteDTO;
import DTOS.RegistroSalidaDTO;
import DTOS.UnidadDTO;
import interfaces.ISubsistemaGestionSalida;
import java.util.List;

/**
 *
 * @author alex
 */
public class SubsistemaGestionSalida implements ISubsistemaGestionSalida {
    
    private final GestorSalidas gestorSalidas;
    private final GestorCambiosAsignacion gestorCambiosAsignacion;

    public SubsistemaGestionSalida() {
        this.gestorSalidas = new GestorSalidas();
        this.gestorCambiosAsignacion = new GestorCambiosAsignacion();
    }

    @Override
    public List<OrdenTransporteDTO> consultarOrdenesListas() {
        return gestorSalidas.consultarOrdenesListas();
    }

    @Override
    public AsignacionOrdenDTO consultarAsignacion(String folio) {
        return gestorSalidas.consultarAsignacion(folio);
    }

    @Override
    public List<CambioAsignacionDTO> consultarHistorialCambios(String folio) {
        return gestorCambiosAsignacion.consultarHistorialCambios(folio);
    }

    @Override
    public List<OperadorDTO> consultarOperadoresDisponibles(OrdenTransporteDTO orden) {
        return gestorCambiosAsignacion.consultarOperadoresDisponibles(orden);
    }

    @Override
    public List<UnidadDTO> consultarUnidadesDisponibles(OrdenTransporteDTO orden) {
        return gestorCambiosAsignacion.consultarUnidadesDisponibles(orden);
    }

    @Override
    public AsignacionOrdenDTO cambiarAsignacion(AsignacionOrdenDTO asignacion, OperadorDTO nuevoOperador,
            UnidadDTO nuevaUnidad, CambioAsignacionDTO datosCambio) {
        return gestorCambiosAsignacion.cambiarAsignacion(asignacion, nuevoOperador, nuevaUnidad, datosCambio);
    }

    @Override
    public RegistroSalidaDTO registrarSalida(RegistroSalidaDTO registro) {
        return gestorSalidas.registrarSalida(registro);
    }
}
