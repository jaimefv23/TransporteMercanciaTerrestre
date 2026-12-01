/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTOS;

import java.io.Serializable;

/**
 *
 * @author Jaime
 */
public class RutaDTO implements Serializable{
    
    private String nombre;
    private String origen;
    private String destino;
    private double distanciaKm;
    private String tiempoEstimado;

    public RutaDTO() {
    }

    public RutaDTO(String nombre, String origen, String destino, double distanciaKm, String tiempoEstimado) {
        this.nombre = nombre;
        this.origen = origen;
        this.destino = destino;
        this.distanciaKm = distanciaKm;
        this.tiempoEstimado = tiempoEstimado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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

    @Override
    public String toString() {
        return "RutaDTO{" + "nombre=" + nombre + ", origen=" + origen + ", destino=" + destino + ", distanciaKm=" + distanciaKm + ", tiempoEstimado=" + tiempoEstimado + '}';
    }
}
