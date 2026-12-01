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
public class DecisionClienteDTO implements Serializable{
    private String idDecision;
    private LocalDate fechaDecision;
    private String tipoDecision;
    private String observaciones;

    public DecisionClienteDTO() {
    }

    public DecisionClienteDTO(String idDecision, LocalDate fechaDecision, String tipoDecision, String observaciones) {
        this.idDecision = idDecision;
        this.fechaDecision = fechaDecision;
        this.tipoDecision = tipoDecision;
        this.observaciones = observaciones;
    }

    public String getIdDecision() {
        return idDecision;
    }

    public void setIdDecision(String idDecision) {
        this.idDecision = idDecision;
    }

    public LocalDate getFechaDecision() {
        return fechaDecision;
    }

    public void setFechaDecision(LocalDate fechaDecision) {
        this.fechaDecision = fechaDecision;
    }

    public String getTipoDecision() {
        return tipoDecision;
    }

    public void setTipoDecision(String tipoDecision) {
        this.tipoDecision = tipoDecision;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
    
    
}
