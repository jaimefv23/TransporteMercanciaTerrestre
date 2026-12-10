/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTOS.CambioAsignacionDTO;
import Entidades.CambioAsignacion;
import Entidades.OrdenTransporte;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author alex
 */
public class CambioAsignacionMapper {
    
    public CambioAsignacionDTO aDTO(CambioAsignacion cambio) {
        if (cambio == null) {
            return null;
        }
        CambioAsignacionDTO dto = new CambioAsignacionDTO();
        dto.setIdCambio(cambio.getIdCambio());
        dto.setFolioOrden(cambio.getOrden() != null ? cambio.getOrden().getFolio() : null);
        dto.setCampo(cambio.getCampo());
        dto.setValorAnterior(cambio.getValorAnterior());
        dto.setValorNuevo(cambio.getValorNuevo());
        dto.setMotivo(cambio.getMotivo());
        dto.setObservaciones(cambio.getObservaciones());
        dto.setRealizadoPor(cambio.getRealizadoPor());
        dto.setFechaHora(cambio.getFechaHora());
        return dto;
    }

    public CambioAsignacion aEntidad(CambioAsignacionDTO dto) {
        if (dto == null) {
            return null;
        }
        CambioAsignacion cambio = new CambioAsignacion();
        cambio.setIdCambio(dto.getIdCambio());
        OrdenTransporte orden = new OrdenTransporte();
        orden.setFolio(dto.getFolioOrden());
        cambio.setOrden(orden);
        cambio.setCampo(dto.getCampo());
        cambio.setValorAnterior(dto.getValorAnterior());
        cambio.setValorNuevo(dto.getValorNuevo());
        cambio.setMotivo(dto.getMotivo());
        cambio.setObservaciones(dto.getObservaciones());
        cambio.setRealizadoPor(dto.getRealizadoPor());
        cambio.setFechaHora(dto.getFechaHora());
        return cambio;
    }

    public List<CambioAsignacionDTO> aDTOLista(List<CambioAsignacion> cambios) {
        List<CambioAsignacionDTO> lista = new ArrayList<>();
        for (CambioAsignacion c : cambios) {
            lista.add(aDTO(c));
        }
        return lista;
    }
}
