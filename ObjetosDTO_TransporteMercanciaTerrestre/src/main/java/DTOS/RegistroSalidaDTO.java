/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTOS;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 *
 * @author xRaid
 */
public class RegistroSalidaDTO implements Serializable {
    
    private String idRegistroSalida;
    private AsignacionOrdenDTO asignacion;
    private boolean mercanciaCoincide;
    private boolean cantidadCorrecta;
    private boolean condicionesVerificadas;
    private boolean operadorPresente;
    private boolean unidadCorrecta;
    private boolean mercanciaCargada;
    private LocalDateTime fechaSalida;
    private String registradoPor;

    public RegistroSalidaDTO() {
    }

    public String getIdRegistroSalida() {
        return idRegistroSalida;
    }

    public void setIdRegistroSalida(String idRegistroSalida) {
        this.idRegistroSalida = idRegistroSalida;
    }

    public AsignacionOrdenDTO getAsignacion() {
        return asignacion;
    }

    public void setAsignacion(AsignacionOrdenDTO asignacion) {
        this.asignacion = asignacion;
    }

    public boolean isMercanciaCoincide() {
        return mercanciaCoincide;
    }

    public void setMercanciaCoincide(boolean mercanciaCoincide) {
        this.mercanciaCoincide = mercanciaCoincide;
    }

    public boolean isCantidadCorrecta() {
        return cantidadCorrecta;
    }

    public void setCantidadCorrecta(boolean cantidadCorrecta) {
        this.cantidadCorrecta = cantidadCorrecta;
    }

    public boolean isCondicionesVerificadas() {
        return condicionesVerificadas;
    }

    public void setCondicionesVerificadas(boolean condicionesVerificadas) {
        this.condicionesVerificadas = condicionesVerificadas;
    }

    public boolean isOperadorPresente() {
        return operadorPresente;
    }

    public void setOperadorPresente(boolean operadorPresente) {
        this.operadorPresente = operadorPresente;
    }

    public boolean isUnidadCorrecta() {
        return unidadCorrecta;
    }

    public void setUnidadCorrecta(boolean unidadCorrecta) {
        this.unidadCorrecta = unidadCorrecta;
    }

    public boolean isMercanciaCargada() {
        return mercanciaCargada;
    }

    public void setMercanciaCargada(boolean mercanciaCargada) {
        this.mercanciaCargada = mercanciaCargada;
    }

    public LocalDateTime getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDateTime fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public String getRegistradoPor() {
        return registradoPor;
    }

    public void setRegistradoPor(String registradoPor) {
        this.registradoPor = registradoPor;
    }
}
