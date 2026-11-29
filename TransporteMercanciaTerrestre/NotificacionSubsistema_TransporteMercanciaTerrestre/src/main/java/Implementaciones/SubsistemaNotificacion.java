/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implementaciones;

import DTOSInfraestructura.CorreoDTOInfraestructura;
import Interfaces.ISubsistemaNotificacion;

/**
 *
 * @author Jaime
 */
public class SubsistemaNotificacion implements ISubsistemaNotificacion {
    
    private final GestorNotificacion gestorNotificacion;

   public SubsistemaNotificacion() {
        this.gestorNotificacion = new GestorNotificacion();
    }
    
    @Override
    public boolean enviarCorreo(CorreoDTOInfraestructura correo) {
        return gestorNotificacion.enviarCorreo(correo);

    }
    
}
