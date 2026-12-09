/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTOS.TipoUnidadDTO;
import Entidades.TipoUnidadEntidad;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jaime
 */
public class TipoUnidadMapper {
    
    public TipoUnidadDTO aDTO(TipoUnidadEntidad tipoUnidad) {
        if (tipoUnidad == null) {
            return null;
        }
        return new TipoUnidadDTO(ConvertidorId.aTexto(tipoUnidad.getId()), tipoUnidad.getNombre(), tipoUnidad.getCapacidadCarga(),
                tipoUnidad.getCapacidadVolumen(), tipoUnidad.getTipoCaja(), tipoUnidad.getCondicionEspecial());
    }

    public TipoUnidadEntidad aEntidad(TipoUnidadDTO dto) {
        if (dto == null) {
            return null;
        }
        return new TipoUnidadEntidad(ConvertidorId.aObjectId(dto.getIdTipoUnidad()), dto.getNombre(), dto.getCapacidadCarga(),
                dto.getCapacidadVolumen(), dto.getTipoCaja(), dto.getCondicionEspecial());
    }

    public List<TipoUnidadDTO> aDTOLista(List<TipoUnidadEntidad> tiposUnidad) {
        List<TipoUnidadDTO> lista = new ArrayList<>();
        for (TipoUnidadEntidad t : tiposUnidad) {
            lista.add(aDTO(t));
        }
        return lista;
    }
}
