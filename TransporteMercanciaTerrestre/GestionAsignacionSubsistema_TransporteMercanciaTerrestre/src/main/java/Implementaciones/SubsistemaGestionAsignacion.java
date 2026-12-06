/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implementaciones;

import DTOS.AsignacionOrdenDTO;
import DTOS.OperadorDTO;
import DTOS.OrdenTransporteDTO;
import DTOS.UnidadDTO;
import Interfaces.ISubsistemaGestionAsignacion;
import java.util.List;

/**
 * Fachada del CU-02
 * @author Jaime
 */
public class SubsistemaGestionAsignacion implements ISubsistemaGestionAsignacion {
    
    private GestorAsignacion gestorAsignacion;
    private GestorUnidades gestorUnidades;
    private GestorOperadores gestorOperadores;

    public SubsistemaGestionAsignacion() {
        this.gestorAsignacion = new GestorAsignacion();
        this.gestorUnidades = new GestorUnidades();
        this.gestorOperadores = new GestorOperadores();
    }

    @Override
    public List<OrdenTransporteDTO> consultarOrdenesPendientes() {
        return gestorAsignacion.consultarOrdenesPendientes();
    }

    @Override
    public List<UnidadDTO> consultarUnidades(OrdenTransporteDTO orden) {
        return gestorUnidades.consultarUnidades(orden);
    }

    @Override
    public AsignacionOrdenDTO asignarUnidad(OrdenTransporteDTO orden, UnidadDTO unidad) {
        return gestorAsignacion.asignarUnidad(orden, unidad);
    }

    @Override
    public List<OperadorDTO> consultarOperadores(OrdenTransporteDTO orden) {
        return gestorOperadores.consultarOperadores(orden);
    }

    @Override
    public AsignacionOrdenDTO asignarOperador(AsignacionOrdenDTO asignacion, OperadorDTO operador) {
        return gestorAsignacion.asignarOperador(asignacion, operador);
    }

    @Override
    public OrdenTransporteDTO finalizarAsignacion(AsignacionOrdenDTO asignacion) {
        return gestorAsignacion.registrarAsignacion(asignacion);
    }
}
