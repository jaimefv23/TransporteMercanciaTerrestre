/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTOS.UsuarioDTO;
import Entidades.Usuario;

/**
 *
 * @author Jaime
 */
public class UsuarioMapper {
    
    public UsuarioDTO aDTO(Usuario usuario) {
        if (usuario == null) {
            return null;
        }
        return new UsuarioDTO(usuario.getIdUsuario(), usuario.getNombre(), usuario.getContrasenia());
    }

    public Usuario aEntidad(UsuarioDTO dto) {
        if (dto == null) {
            return null;
        }
        return new Usuario(dto.getIdUsuario(), dto.getNombre(), dto.getContrasenia());
    }
}
