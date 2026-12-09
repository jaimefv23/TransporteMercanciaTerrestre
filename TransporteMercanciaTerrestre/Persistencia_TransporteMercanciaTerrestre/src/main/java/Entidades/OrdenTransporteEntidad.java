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
public class OrdenTransporteEntidad {
    
    private ObjectId idOrdenTransporte;
    private String folio;
    private LocalDate fechaEmision;
    private String estado;
    private double importeAutorizado;
    private String condicionesAcordadas;
    private SolicitudTransporteEntidad solicitud;
    private CotizacionEntidad cotizacion;

    public OrdenTransporteEntidad() {
    }

    public ObjectId getId() {
        return idOrdenTransporte;
    }

    public void setId(ObjectId idOrdenTransporte) {
        this.idOrdenTransporte = idOrdenTransporte;
    }

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getImporteAutorizado() {
        return importeAutorizado;
    }

    public void setImporteAutorizado(double importeAutorizado) {
        this.importeAutorizado = importeAutorizado;
    }

    public String getCondicionesAcordadas() {
        return condicionesAcordadas;
    }

    public void setCondicionesAcordadas(String condicionesAcordadas) {
        this.condicionesAcordadas = condicionesAcordadas;
    }

    public SolicitudTransporteEntidad getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(SolicitudTransporteEntidad solicitud) {
        this.solicitud = solicitud;
    }

    public CotizacionEntidad getCotizacion() {
        return cotizacion;
    }

    public void setCotizacion(CotizacionEntidad cotizacion) {
        this.cotizacion = cotizacion;
    }
    
    
}
