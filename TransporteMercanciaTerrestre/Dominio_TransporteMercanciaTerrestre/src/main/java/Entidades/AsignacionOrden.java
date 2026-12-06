/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.time.LocalDate;

/**
 *
 * @author Jaime
 */
public class AsignacionOrden {
    
    private String idAsignacion;
    private OrdenTransporte orden;
    private Unidad unidad;
    private Operador operador;
    private LocalDate fechaAsignacion;

    public AsignacionOrden() {
    }

    public AsignacionOrden(String idAsignacion, OrdenTransporte orden, Unidad unidad, Operador operador, LocalDate fechaAsignacion) {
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

    public OrdenTransporte getOrden() {
        return orden;
    }

    public void setOrden(OrdenTransporte orden) {
        this.orden = orden;
    }

    public Unidad getUnidad() {
        return unidad;
    }

    public void setUnidad(Unidad unidad) {
        this.unidad = unidad;
    }

    public Operador getOperador() {
        return operador;
    }

    public void setOperador(Operador operador) {
        this.operador = operador;
    }

    public LocalDate getFechaAsignacion() {
        return fechaAsignacion;
    }

    public void setFechaAsignacion(LocalDate fechaAsignacion) {
        this.fechaAsignacion = fechaAsignacion;
    }
    
    
}
