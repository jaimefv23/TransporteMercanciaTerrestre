/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTOS.TipoUnidadDTO;
import Entidades.TipoUnidad;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jaime
 */
public class TipoUnidadMapper {
    
    public TipoUnidadDTO aDTO(TipoUnidad tipoUnidad) {
        if (tipoUnidad == null) {
            return null;
        }
        return new TipoUnidadDTO(tipoUnidad.getIdTipoUnidad(), tipoUnidad.getNombre(), tipoUnidad.getCapacidadCarga(),
                tipoUnidad.getCapacidadVolumen(), tipoUnidad.getTipoCaja(), tipoUnidad.getCondicionEspecial());
    }

    public TipoUnidad aEntidad(TipoUnidadDTO dto) {
        if (dto == null) {
            return null;
        }
        return new TipoUnidad(dto.getIdTipoUnidad(), dto.getNombre(), dto.getCapacidadCarga(),
                dto.getCapacidadVolumen(), dto.getTipoCaja(), dto.getCondicionEspecial());
    }

    public List<TipoUnidadDTO> aDTOLista(List<TipoUnidad> tiposUnidad) {
        List<TipoUnidadDTO> lista = new ArrayList<>();
        for (TipoUnidad t : tiposUnidad) {
            lista.add(aDTO(t));
        }
        return lista;
    }
}
