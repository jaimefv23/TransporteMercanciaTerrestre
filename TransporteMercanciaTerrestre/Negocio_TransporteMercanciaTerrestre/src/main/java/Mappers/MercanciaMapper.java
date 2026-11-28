/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTOS.MercanciaDTO;
import Entidades.Mercancia;

/**
 *
 * @author Jaime
 */
public class MercanciaMapper {
    
    public MercanciaDTO aDTO(Mercancia mercancia) {
        if (mercancia == null) {
            return null;
        }
        MercanciaDTO dto = new MercanciaDTO();
        dto.setIdMercancia(mercancia.getIdMercancia());
        dto.setNombre(mercancia.getNombre());
        dto.setCantidad(mercancia.getCantidad());
        dto.setTipoEmpaque(mercancia.getTipoEmpaque());
        dto.setPeso(mercancia.getPeso());
        dto.setLargo(mercancia.getLargo());
        dto.setAncho(mercancia.getAncho());
        dto.setAlto(mercancia.getAlto());
        dto.setInfoAdicional(mercancia.getInfoAdicional());
        dto.setCondicionesEsp(mercancia.getCondicionesEsp());
        return dto;
    }

    public Mercancia aEntidad(MercanciaDTO dto) {
        if (dto == null) {
            return null;
        }
        return new Mercancia(dto.getIdMercancia(), dto.getNombre(), dto.getCantidad(), dto.getTipoEmpaque(),
                dto.getPeso(), dto.getLargo(), dto.getAncho(), dto.getAlto(),
                dto.getInfoAdicional(), dto.getCondicionesEsp());
    }
}
