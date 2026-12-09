/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTOS.UsuarioDTO;
import Entidades.UsuarioEntidad;

/**
 *
 * @author Jaime
 */
public class UsuarioMapper {
    
    public UsuarioDTO aDTO(UsuarioEntidad usuario) {
        if (usuario == null) {
            return null;
        }
        return new UsuarioDTO(ConvertidorId.aTexto(usuario.getId()), usuario.getNombre(), usuario.getContrasenia());
    }

    public UsuarioEntidad aEntidad(UsuarioDTO dto) {
        if (dto == null) {
            return null;
        }
        return new UsuarioEntidad(ConvertidorId.aObjectId(dto.getIdUsuario()), dto.getNombre(), dto.getContrasenia());
    }
}
