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
public class CotizacionEntidad {
    
    private ObjectId idCotizacion;
    private LocalDate fechaEmision;
    private double subtotal;
    private double descuento;
    private double iva;
    private double total;
    private String estado;
    private List<DetalleCotizacionEntidad> detalles = new ArrayList<>();
    private List<ServicioPropuestaEntidad> servicios = new ArrayList<>();

    public CotizacionEntidad() {
    }

    public ObjectId getId() {
        return idCotizacion;
    }

    public void setId(ObjectId idCotizacion) {
        this.idCotizacion = idCotizacion;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    public double getIva() {
        return iva;
    }

    public void setIva(double iva) {
        this.iva = iva;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<DetalleCotizacionEntidad> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleCotizacionEntidad> detalles) {
        this.detalles = detalles;
    }

    public List<ServicioPropuestaEntidad> getServicios() {
        return servicios;
    }

    public void setServicios(List<ServicioPropuestaEntidad> servicios) {
        this.servicios = servicios;
    }
        
}
