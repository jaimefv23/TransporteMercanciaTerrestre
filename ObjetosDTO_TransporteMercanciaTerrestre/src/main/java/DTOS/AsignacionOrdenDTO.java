/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTOS;

import java.io.Serializable;
import java.time.LocalDate;

/**
 *
 * @author Jaime
 */
public class AsignacionOrdenDTO implements Serializable {
    
    private String idAsignacion;
    private OrdenTransporteDTO orden;
    private UnidadDTO unidad;
    private OperadorDTO operador;
    private LocalDate fechaAsignacion;

    public AsignacionOrdenDTO() {
    }

    public AsignacionOrdenDTO(String idAsignacion, OrdenTransporteDTO orden, UnidadDTO unidad, OperadorDTO operador, LocalDate fechaAsignacion) {
        this.idAsignacion = idAsignacion;
        this.orden = orden;
        this.unidad = unidad;
        this.operador = operador;
        this.fechaAsignacion = fechaAsignacion;
    }
    
    

    public String getIdAsignacion() {
        return idAsignacion;
    }

    public void setIdAsignacion(String idAsignacion) {
        this.idAsignacion = idAsignacion;
    }

    public OrdenTransporteDTO getOrden() {
        return orden;
    }

    public void setOrden(OrdenTransporteDTO orden) {
        this.orden = orden;
    }

    public UnidadDTO getUnidad() {
        return unidad;
    }

    public void setUnidad(UnidadDTO unidad) {
        this.unidad = unidad;
    }

    public OperadorDTO getOperador() {
        return operador;
    }

    public void setOperador(OperadorDTO operador) {
        this.operador = operador;
    }

    public LocalDate getFechaAsignacion() {
        return fechaAsignacion;
    }

    public void setFechaAsignacion(LocalDate fechaAsignacion) {
        this.fechaAsignacion = fechaAsignacion;
    }
    
    
    
}
