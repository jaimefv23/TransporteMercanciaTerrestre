/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.time.LocalDate;
import org.bson.types.ObjectId;

/**
 *
 * @author Jaime
 */
public class PropuestaOperativaEntidad {
    
    private ObjectId idPropuesta;
    private LocalDate fecha;
    private String estado;
    private TipoUnidadEntidad tipoUnidad;
    private RutaEntidad ruta;
    private CotizacionEntidad cotizacion;

    public PropuestaOperativaEntidad() {
    }

    public ObjectId getId() {
        return idPropuesta;
    }

    public void setId(ObjectId idPropuesta) {
        this.idPropuesta = idPropuesta;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public TipoUnidadEntidad getTipoUnidad() {
        return tipoUnidad;
    }

    public void setTipoUnidad(TipoUnidadEntidad tipoUnidad) {
        this.tipoUnidad = tipoUnidad;
    }

    public RutaEntidad getRuta() {
        return ruta;
    }

    public void setRuta(RutaEntidad ruta) {
        this.ruta = ruta;
    }

    public CotizacionEntidad getCotizacion() {
        return cotizacion;
    }

    public void setCotizacion(CotizacionEntidad cotizacion) {
        this.cotizacion = cotizacion;
    }
    
    
}
