/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTOS;

import java.io.Serializable;
import java.time.LocalDate;

/**
 *
 * @author Jaime
 */
public class UnidadDTO implements Serializable {
    
    private String idUnidad;
    private String nombre;
    private TipoUnidadDTO tipoUnidad;
    private LocalDate fechaDisponibilidad;
    private String disponibilidad; // la cálcula el gestor comparando fechaDispnibilidad en la fecha de salida de la orden 

    public UnidadDTO() {
    }

    public UnidadDTO(String idUnidad, String nombre, TipoUnidadDTO tipoUnidad, LocalDate fechaDisponibilidad, String disponibilidad) {
        this.idUnidad = idUnidad;
        this.nombre = nombre;
        this.tipoUnidad = tipoUnidad;
        this.fechaDisponibilidad = fechaDisponibilidad;
        this.disponibilidad = disponibilidad;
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

    public TipoUnidadDTO getTipoUnidad() {
        return tipoUnidad;
    }

    public void setTipoUnidad(TipoUnidadDTO tipoUnidad) {
        this.tipoUnidad = tipoUnidad;
    }

    public LocalDate getFechaDisponibilidad() {
        return fechaDisponibilidad;
    }

    public void setFechaDisponibilidad(LocalDate fechaDisponibilidad) {
        this.fechaDisponibilidad = fechaDisponibilidad;
    }

    public String getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(String disponibilidad) {
        this.disponibilidad = disponibilidad;
    }
    
    
}
