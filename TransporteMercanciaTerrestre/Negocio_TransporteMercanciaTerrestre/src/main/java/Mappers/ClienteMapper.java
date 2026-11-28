/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTOS.ClienteDTO;
import Entidades.Cliente;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jaime
 */
public class ClienteMapper {
    
    public ClienteDTO aDTO(Cliente cliente) {
        if (cliente == null) {
            return null;
        }
        return new ClienteDTO(cliente.getIdCliente(), cliente.getNombre(), cliente.getCorreo(), cliente.getRfc(), cliente.getTelefono());
    }

    public Cliente aEntidad(ClienteDTO dto) {
        if (dto == null) {
            return null;
        }
        return new Cliente(dto.getIdCliente(), dto.getNombre(), dto.getCorreo(), dto.getRFC(), dto.getTelefono());
    }

    public List<ClienteDTO> aDTOLista(List<Cliente> clientes) {
        List<ClienteDTO> lista = new ArrayList<>();
        for (Cliente c : clientes) {
            lista.add(aDTO(c));
        }
        return lista;
    }
}
