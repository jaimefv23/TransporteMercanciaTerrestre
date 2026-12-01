/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;

import DTOS.UsuarioDTO;
import interfaces.ISubsistemaInicioSesion;
import java.util.logging.Logger;

/**
 *
 * @author tolan
 */
public class SubsistemaInicioSesion implements ISubsistemaInicioSesion {
    
    private static final Logger LOG = Logger.getLogger(SubsistemaInicioSesion.class.getName());
    
    private ValidadorCredenciales validador;
    private GestorSesion gestorSesion;

    public SubsistemaInicioSesion() {
        this.validador = new ValidadorCredenciales();
        this.gestorSesion = new GestorSesion();
    }

    @Override
    public UsuarioDTO autenticarUsuario(String nombre, String contrasena) {
        UsuarioDTO usuario = validador.verificarCredenciales(nombre, contrasena);
        if (validador.usuarioActivo(usuario)) {
            gestorSesion.abrirSesion(usuario);
            LOG.info("Inicio de sesión correcto: " + usuario.getNombre() + " (" + usuario.getIdUsuario() + ")");
            return usuario;
        }
        LOG.warning("Intento de inicio de sesión fallido con el usuario: " + nombre);
        return null;
    }

    @Override
    public boolean cerrarSesion(String idUsuario) {
        boolean cerrada = gestorSesion.cerrarSesion(idUsuario);
        LOG.info(cerrada ? "Sesión cerrada: " + idUsuario : "No había sesión abierta para: " + idUsuario);
        return cerrada;
    }

    @Override
    public boolean validarSesionActiva(String idUsuario) {
        return gestorSesion.existeSesion(idUsuario);
    }
}