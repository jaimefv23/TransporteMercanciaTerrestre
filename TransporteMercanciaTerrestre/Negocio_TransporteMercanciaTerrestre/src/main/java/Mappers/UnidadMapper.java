/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTOS.UnidadDTO;
import Entidades.Unidad;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jaime
 */
public class UnidadMapper {
    
     private final TipoUnidadMapper tipoUnidadMapper = new TipoUnidadMapper();

   public UnidadDTO aDTO(Unidad unidad) {
        if (unidad == null) {
            return null;
        }
        return new UnidadDTO(unidad.getIdUnidad(), unidad.getNombre(),
                tipoUnidadMapper.aDTO(unidad.getTipoUnidad()), unidad.getFechaDisponibilidad(), null);
    }

    public Unidad aEntidad(UnidadDTO dto) {
        if (dto == null) {
            return null;
        }
  
        return new Unidad(dto.getIdUnidad(), dto.getNombre(), tipoUnidadMapper.aEntidad(dto.getTipoUnidad()), dto.getFechaDisponibilidad());
    }

    public List<UnidadDTO> aDTOLista(List<Unidad> unidades) {
        List<UnidadDTO> lista = new ArrayList<>();
        for (Unidad u : unidades) {
            lista.add(aDTO(u));
        }
        return lista;
    }
}
