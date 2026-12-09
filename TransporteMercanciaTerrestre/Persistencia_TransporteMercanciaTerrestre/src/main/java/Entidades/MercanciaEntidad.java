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
public class MercanciaEntidad {
    
    private ObjectId idMercancia;
    private String nombre;
    private int cantidad;
    private String tipoEmpaque;
    private double peso;
    private double largo;
    private double ancho;
    private double alto;
    private String infoAdicional;
    private String condicionesEsp;

    public MercanciaEntidad() {
    }

    public MercanciaEntidad(ObjectId idMercancia, String nombre, int cantidad, String tipoEmpaque, double peso, double largo, double ancho, double alto, String infoAdicional, String condicionesEsp) {
        this.idMercancia = idMercancia;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.tipoEmpaque = tipoEmpaque;
        this.peso = peso;
        this.largo = largo;
        this.ancho = ancho;
        this.alto = alto;
        this.infoAdicional = infoAdicional;
        this.condicionesEsp = condicionesEsp;
    }

    public ObjectId getId() {
        return idMercancia;
    }

    public void setId(ObjectId idMercancia) {
        this.idMercancia = idMercancia;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getTipoEmpaque() {
        return tipoEmpaque;
    }

    public void setTipoEmpaque(String tipoEmpaque) {
        this.tipoEmpaque = tipoEmpaque;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getLargo() {
        return largo;
    }

    public void setLargo(double largo) {
        this.largo = largo;
    }

    public double getAncho() {
        return ancho;
    }

    public void setAncho(double ancho) {
        this.ancho = ancho;
    }

    public double getAlto() {
        return alto;
    }

    public void setAlto(double alto) {
        this.alto = alto;
    }

    public String getInfoAdicional() {
        return infoAdicional;
    }

    public void setInfoAdicional(String infoAdicional) {
        this.infoAdicional = infoAdicional;
    }

    public String getCondicionesEsp() {
        return condicionesEsp;
    }

    public void setCondicionesEsp(String condicionesEsp) {
        this.condicionesEsp = condicionesEsp;
    }
    
    
}
