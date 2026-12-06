/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTOS;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jaime
 */
public class OrdenTransporteDTO implements Serializable{
    private String idOrdenTransporte;
    private String folio;
    private LocalDate fechaEmision;
    private String estado;
    private double importeAutorizado;
    private String condicionesAcordadas;
    
    private LocalDate fechaSalida;
    private TipoUnidadDTO tipoUnidad;
    private String cliente;
    private String origen;
    private String destino;
    private String mercancia;
    private String tiempoEstimado;
    private String ruta;
    private List<String> servicios = new ArrayList<>();

    public OrdenTransporteDTO() {
    }

    public OrdenTransporteDTO(String idOrdenTransporte, String folio, LocalDate fechaEmision, String estado, double importeAutorizado, String condicionesAcordadas) {
        this.idOrdenTransporte = idOrdenTransporte;
        this.folio = folio;
        this.fechaEmision = fechaEmision;
        this.estado = estado;
        this.importeAutorizado = importeAutorizado;
        this.condicionesAcordadas = condicionesAcordadas;
    }

    public String getIdOrdenTransporte() {
        return idOrdenTransporte;
    }

    public void setIdOrdenTransporte(String idOrdenTransporte) {
        this.idOrdenTransporte = idOrdenTransporte;
    }

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getImporteAutorizado() {
        return importeAutorizado;
    }

    public void setImporteAutorizado(double importeAutorizado) {
        this.importeAutorizado = importeAutorizado;
    }

    public String getCondicionesAcordadas() {
        return condicionesAcordadas;
    }

    public void setCondicionesAcordadas(String condicionesAcordadas) {
        this.condicionesAcordadas = condicionesAcordadas;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public TipoUnidadDTO getTipoUnidad() {
        return tipoUnidad;
    }

    public void setTipoUnidad(TipoUnidadDTO tipoUnidad) {
        this.tipoUnidad = tipoUnidad;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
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

    public String getMercancia() {
        return mercancia;
    }

    public void setMercancia(String mercancia) {
        this.mercancia = mercancia;
    }

    public String getTiempoEstimado() {
        return tiempoEstimado;
    }

    public void setTiempoEstimado(String tiempoEstimado) {
        this.tiempoEstimado = tiempoEstimado;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public List<String> getServicios() {
        return servicios;
    }

    public void setServicios(List<String> servicios) {
        this.servicios = servicios;
    }
    
    
}
