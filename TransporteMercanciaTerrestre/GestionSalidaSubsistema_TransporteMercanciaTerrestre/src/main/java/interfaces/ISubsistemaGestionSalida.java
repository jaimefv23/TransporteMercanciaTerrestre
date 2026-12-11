/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaces;

import DTOS.AsignacionOrdenDTO;
import DTOS.CambioAsignacionDTO;
import DTOS.OperadorDTO;
import DTOS.OrdenTransporteDTO;
import DTOS.RegistroSalidaDTO;
import DTOS.UnidadDTO;
import java.util.List;

/**
 *
 * @author alex
 */
public interface ISubsistemaGestionSalida {
    
    public abstract List<OrdenTransporteDTO> consultarOrdenesListas();

    public abstract AsignacionOrdenDTO consultarAsignacion(String folio);

    public abstract List<CambioAsignacionDTO> consultarHistorialCambios(String folio);

    public abstract List<OperadorDTO> consultarOperadoresDisponibles(OrdenTransporteDTO orden);

    public abstract List<UnidadDTO> consultarUnidadesDisponibles(OrdenTransporteDTO orden);

    public abstract AsignacionOrdenDTO cambiarAsignacion(AsignacionOrdenDTO asignacion, OperadorDTO nuevoOperador,
            UnidadDTO nuevaUnidad, CambioAsignacionDTO datosCambio);

    public abstract RegistroSalidaDTO registrarSalida(RegistroSalidaDTO registro);
    
}
