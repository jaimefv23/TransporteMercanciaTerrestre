/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTOS.ClienteDTO;
import Entidades.ClienteEntidad;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jaime
 */
public class ClienteMapper {
    
    public ClienteDTO aDTO(ClienteEntidad cliente) {
        if (cliente == null) {
            return null;
        }
        return new ClienteDTO(ConvertidorId.aTexto(cliente.getId()), cliente.getNombre(), cliente.getCorreo(), cliente.getRfc(), cliente.getTelefono());
    }

    public ClienteEntidad aEntidad(ClienteDTO dto) {
        if (dto == null) {
            return null;
        }
        return new ClienteEntidad(ConvertidorId.aObjectId(dto.getIdCliente()), dto.getNombre(), dto.getCorreo(), dto.getRFC(), dto.getTelefono());
    }

    public List<ClienteDTO> aDTOLista(List<ClienteEntidad> clientes) {
        List<ClienteDTO> lista = new ArrayList<>();
        for (ClienteEntidad c : clientes) {
            lista.add(aDTO(c));
        }
        return lista;
    }
}
