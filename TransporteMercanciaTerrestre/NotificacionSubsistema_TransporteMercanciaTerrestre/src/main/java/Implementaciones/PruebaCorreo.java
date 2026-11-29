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
public class PruebaCorreo {
    public static void main(String[] args) {
        System.out.println("¿Hay llave? " + (System.getenv("SENDGRID_API_KEY") != null));
        System.out.println("Remitente: " + System.getenv("SENDGRID_REMITENTE"));

        ISubsistemaNotificacion notificacion = new SubsistemaNotificacion();
        boolean enviado = notificacion.enviarCorreo(new CorreoDTOInfraestructura(
                "themaster3722@gmail.com", "Prueba TransporteMercancia", "Hola, este es un correo de prueba."));
        System.out.println("¿Se envió? " + enviado);
    }
}
