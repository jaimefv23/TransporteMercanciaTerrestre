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
public class RutaEntidad {
    
    private ObjectId idRuta;
    private String nombre;
    private double distanciaKm;
    private String tiempoEstimado;

    public RutaEntidad() {
    }

    public RutaEntidad(ObjectId idRuta, String nombre, double distanciaKm, String tiempoEstimado) {
        this.idRuta = idRuta;
        this.nombre = nombre;
        this.distanciaKm = distanciaKm;
        this.tiempoEstimado = tiempoEstimado;
    }

    public ObjectId getId() {
        return idRuta;
    }

    public void setId(ObjectId idRuta) {
        this.idRuta = idRuta;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    public String getTiempoEstimado() {
        return tiempoEstimado;
    }

    public void setTiempoEstimado(String tiempoEstimado) {
        this.tiempoEstimado = tiempoEstimado;
    }
    
    

}
