/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTOS.OperadorDTO;
import Entidades.Operador;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jaime
 */
public class OperadorMapper {
    
     public OperadorDTO aDTO(Operador operador) {
        if (operador == null) {
            return null;
        }
        return new OperadorDTO(operador.getIdOperador(), operador.getNombre(), operador.getAntiguedad(),
                operador.getNumeroViajes(), operador.getFechaDisponibilidad(), null);
    }

    public Operador aEntidad(OperadorDTO dto) {
        if (dto == null) {
            return null;
        }
        return new Operador(dto.getIdOperador(), dto.getNombre(), dto.getAntiguedad(),
                dto.getNumeroViajes(), dto.getFechaDisponibilidad());
    }

    public List<OperadorDTO> aDTOLista(List<Operador> operadores) {
        List<OperadorDTO> lista = new ArrayList<>();
        for (Operador o : operadores) {
            lista.add(aDTO(o));
        }
        return lista;
    }

}
