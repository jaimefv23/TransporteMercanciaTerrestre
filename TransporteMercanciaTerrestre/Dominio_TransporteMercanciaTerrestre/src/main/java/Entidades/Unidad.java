/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.time.LocalDate;

/**
 *
 * @author Jaime
 */
public class Unidad {
    
    private String idUnidad;
    private String nombre;
    private TipoUnidad tipoUnidad;
    private LocalDate fechaDisponibilidad;  // a partir de esta fecha se compara con la fecha de salida de la orden

    public Unidad() {
    }

    public Unidad(String idUnidad, String nombre, TipoUnidad tipoUnidad, LocalDate fechaDisponibilidad) {
        this.idUnidad = idUnidad;
        this.nombre = nombre;
        this.tipoUnidad = tipoUnidad;
        this.fechaDisponibilidad = fechaDisponibilidad;
    }

    public String getIdUnidad() {
        return idUnidad;
    }

    public void setIdUnidad(String idUnidad) {
        this.idUnidad = idUnidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public TipoUnidad getTipoUnidad() {
        return tipoUnidad;
    }

    public void setTipoUnidad(TipoUnidad tipoUnidad) {
        this.tipoUnidad = tipoUnidad;
    }

    public LocalDate getFechaDisponibilidad() {
        return fechaDisponibilidad;
    }

    public void setFechaDisponibilidad(LocalDate fechaDisponibilidad) {
        this.fechaDisponibilidad = fechaDisponibilidad;
    }
    
    
}
