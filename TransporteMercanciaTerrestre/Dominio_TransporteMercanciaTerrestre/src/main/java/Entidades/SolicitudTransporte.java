/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jaime
 */
public class SolicitudTransporte {
    
    private String folio;
    private LocalDate fechaRegistro;
    private LocalDate fechaCarga;
    private LocalDate fechaEntrega;
    private String condiciones;
    private String observaciones;
    private String estado;
    private String motivoCancelacion;
    private Cliente cliente;
    private PuntoTraslado origen;
    private PuntoTraslado destino;
    private List<Mercancia> mercancias = new ArrayList<>();
    private PropuestaOperativa propuesta;

    public SolicitudTransporte() {
    }

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public LocalDate getFechaCarga() {
        return fechaCarga;
    }

    public void setFechaCarga(LocalDate fechaCarga) {
        this.fechaCarga = fechaCarga;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getCondiciones() {
        return condiciones;
    }

    public void setCondiciones(String condiciones) {
        this.condiciones = condiciones;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getMotivoCancelacion() {
        return motivoCancelacion;
    }

    public void setMotivoCancelacion(String motivoCancelacion) {
        this.motivoCancelacion = motivoCancelacion;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public PuntoTraslado getOrigen() {
        return origen;
    }

    public void setOrigen(PuntoTraslado origen) {
        this.origen = origen;
    }

    public PuntoTraslado getDestino() {
        return destino;
    }

    public void setDestino(PuntoTraslado destino) {
        this.destino = destino;
    }

    public List<Mercancia> getMercancias() {
        return mercancias;
    }

    public void setMercancias(List<Mercancia> mercancias) {
        this.mercancias = mercancias;
    }

    public PropuestaOperativa getPropuesta() {
        return propuesta;
    }

    public void setPropuesta(PropuestaOperativa propuesta) {
        this.propuesta = propuesta;
    }
    
    
}
