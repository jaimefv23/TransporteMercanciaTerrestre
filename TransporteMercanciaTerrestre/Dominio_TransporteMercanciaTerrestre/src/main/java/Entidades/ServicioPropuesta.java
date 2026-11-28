/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

/**
 *
 * @author Jaime
 */
public class ServicioPropuesta {
    
    private String idServicioPropuesta;
    private String observaciones;
    private Servicio servicio;

    public ServicioPropuesta() {
    }
    
    public String getIdServicioPropuesta() {
        return idServicioPropuesta;
    }

    public void setIdServicioPropuesta(String idServicioPropuesta) {
        this.idServicioPropuesta = idServicioPropuesta;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public void setServicio(Servicio servicio) {
        this.servicio = servicio;
    }
    
    
}
