/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import Almacen.AlmacenTemporal;
import DTOS.UsuarioDTO;
import Entidades.Usuario;
import Mappers.UsuarioMapper;

/**
 *
 * @author Jaime
 */
public class UsuarioBO implements IUsuarioBO {
    
    private final AlmacenTemporal almacen;
    private final UsuarioMapper mapper;

    UsuarioBO() {
        this.almacen = AlmacenTemporal.getInstancia();
        this.mapper = new UsuarioMapper();
    }

    @Override
    public UsuarioDTO consultarPorNombre(String nomUsuario) {
        if (nomUsuario == null || nomUsuario.isBlank()) {
            return null;
        }
        for (Usuario u : almacen.getUsuarios()) {
            if (u.getNombre().equalsIgnoreCase(nomUsuario.trim())) {
                return mapper.aDTO(u);
            }
        }
        return null;
    }
}
