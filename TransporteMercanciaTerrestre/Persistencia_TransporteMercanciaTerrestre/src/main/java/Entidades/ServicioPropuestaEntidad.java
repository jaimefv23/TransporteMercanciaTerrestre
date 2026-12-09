/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import org.bson.types.ObjectId;

/**
 *
 * @author Jaime
 */
public class ServicioPropuestaEntidad {
    
    private ObjectId idServicioPropuesta;
    private String observaciones;
    private ServicioEntidad servicio;

    public ServicioPropuestaEntidad() {
    }
    
    public ObjectId getId() {
        return idServicioPropuesta;
    }

    public void setId(ObjectId idServicioPropuesta) {
        this.idServicioPropuesta = idServicioPropuesta;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public ServicioEntidad getServicio() {
        return servicio;
    }

    public void setServicio(ServicioEntidad servicio) {
        this.servicio = servicio;
    }
    
    
}
