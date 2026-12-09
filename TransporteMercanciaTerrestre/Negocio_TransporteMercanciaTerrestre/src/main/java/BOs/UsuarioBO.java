/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import DTOS.UsuarioDTO;
import Entidades.UsuarioEntidad;
import Excepciones.PersistenciaException;
import Interfaces.IUsuarioDAO;
import Mappers.UsuarioMapper;

/**
 *
 * @author Jaime
 */
public class UsuarioBO implements IUsuarioBO {
    
    private final IUsuarioDAO usuarioDAO;
    private final UsuarioMapper mapper;

    UsuarioBO(IUsuarioDAO usuarioDAO) {
        this.usuarioDAO = usuarioDAO;
        this.mapper = new UsuarioMapper();
    }

    @Override
    public UsuarioDTO consultarPorNombre(String nomUsuario) {
        try {
            if (nomUsuario == null || nomUsuario.isBlank()) {
                return null;
            }
            for (UsuarioEntidad u : usuarioDAO.obtenerTodos()) {
                if (u.getNombre().equalsIgnoreCase(nomUsuario.trim())) {
                    return mapper.aDTO(u);
                }
            }
        } catch (PersistenciaException ex) {
            System.err.println("Error al encontrar Usuarios" + ex.getMessage());
        }
        return null;
    }
}
