/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTOSInfraestructura;

import java.io.Serializable;

/**
 *
 * @author Jaime
 */
public class RutaDTOInfraestructura implements Serializable{
    
    private String origen;
    private String destino;
    private String nombre;
    private double distanciaKm;
    private String tiempoEstimado;

    public RutaDTOInfraestructura() {
    }

    public RutaDTOInfraestructura(String origen, String destino, String nombre, double distanciaKm, String tiempoEstimado) {
        this.origen = origen;
        this.destino = destino;
        this.nombre = nombre;
        this.distanciaKm = distanciaKm;
        this.tiempoEstimado = tiempoEstimado;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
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
