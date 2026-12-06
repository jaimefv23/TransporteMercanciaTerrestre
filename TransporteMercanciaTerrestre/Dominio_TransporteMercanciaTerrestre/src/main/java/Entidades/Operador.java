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
public class Operador {
    
    private String idOperador;
    private String nombre;
    private String antiguedad;
    private int numeroViajes;
    private LocalDate fechaDisponibilidad;   // a partir de esta fecha se compara con la fecha de salida de la orden

    public Operador() {
    }

    public Operador(String idOperador, String nombre, String antiguedad, int numeroViajes, LocalDate fechaDisponibilidad) {
        this.idOperador = idOperador;
        this.nombre = nombre;
        this.antiguedad = antiguedad;
        this.numeroViajes = numeroViajes;
        this.fechaDisponibilidad = fechaDisponibilidad;
    }

    public String getIdOperador() {
        return idOperador;
    }

    public void setIdOperador(String idOperador) {
        this.idOperador = idOperador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAntiguedad() {
        return antiguedad;
    }

    public void setAntiguedad(String antiguedad) {
        this.antiguedad = antiguedad;
    }

    public int getNumeroViajes() {
        return numeroViajes;
    }

    public void setNumeroViajes(int numeroViajes) {
        this.numeroViajes = numeroViajes;
    }

    public LocalDate getFechaDisponibilidad() {
        return fechaDisponibilidad;
    }

    public void setFechaDisponibilidad(LocalDate fechaDisponibilidad) {
        this.fechaDisponibilidad = fechaDisponibilidad;
    }
    
    
}
