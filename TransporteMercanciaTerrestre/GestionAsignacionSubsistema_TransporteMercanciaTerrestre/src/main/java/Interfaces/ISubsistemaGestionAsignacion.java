/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import DTOS.AsignacionOrdenDTO;
import DTOS.OperadorDTO;
import DTOS.OrdenTransporteDTO;
import DTOS.UnidadDTO;
import java.util.List;

// CU-02!

/**
 *
 * @author Jaime
 */
public interface ISubsistemaGestionAsignacion {
    
    public abstract List<OrdenTransporteDTO> consultarOrdenesPendientes();

    public abstract List<UnidadDTO> consultarUnidades(OrdenTransporteDTO orden);

    public abstract AsignacionOrdenDTO asignarUnidad(OrdenTransporteDTO orden, UnidadDTO unidad);

    public abstract List<OperadorDTO> consultarOperadores(OrdenTransporteDTO orden);

    public abstract AsignacionOrdenDTO asignarOperador(AsignacionOrdenDTO asignacion, OperadorDTO operador);

    public abstract OrdenTransporteDTO finalizarAsignacion(AsignacionOrdenDTO asignacion);
}
