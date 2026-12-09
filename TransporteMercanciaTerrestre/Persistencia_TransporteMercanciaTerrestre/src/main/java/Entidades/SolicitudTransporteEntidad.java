/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author Jaime
 */
public class SolicitudTransporteEntidad {
    
    private ObjectId idSolicitud;
    private String folio;
    private LocalDate fechaRegistro;
    private LocalDate fechaCarga;
    private LocalDate fechaEntrega;
    private String condiciones;
    private String observaciones;
    private String estado;
    private String motivoCancelacion;
    private ClienteEntidad cliente;
    private PuntoTrasladoEntidad origen;
    private PuntoTrasladoEntidad destino;
    private List<MercanciaEntidad> mercancias = new ArrayList<>();
    private PropuestaOperativaEntidad propuesta;

    public SolicitudTransporteEntidad() {
    }

    public ObjectId getId() {
        return idSolicitud;
    }

    public void setId(ObjectId idSolicitud) {
        this.idSolicitud = idSolicitud;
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

    public ClienteEntidad getCliente() {
        return cliente;
    }

    public void setCliente(ClienteEntidad cliente) {
        this.cliente = cliente;
    }

    public PuntoTrasladoEntidad getOrigen() {
        return origen;
    }

    public void setOrigen(PuntoTrasladoEntidad origen) {
        this.origen = origen;
    }

    public PuntoTrasladoEntidad getDestino() {
        return destino;
    }

    public void setDestino(PuntoTrasladoEntidad destino) {
        this.destino = destino;
    }

    public List<MercanciaEntidad> getMercancias() {
        return mercancias;
    }

    public void setMercancias(List<MercanciaEntidad> mercancias) {
        this.mercancias = mercancias;
    }

    public PropuestaOperativaEntidad getPropuesta() {
        return propuesta;
    }

    public void setPropuesta(PropuestaOperativaEntidad propuesta) {
        this.propuesta = propuesta;
    }
    
    
}
