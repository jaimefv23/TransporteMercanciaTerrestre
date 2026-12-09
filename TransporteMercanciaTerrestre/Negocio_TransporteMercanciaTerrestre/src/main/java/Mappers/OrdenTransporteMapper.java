/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTOS.OrdenTransporteDTO;
import Entidades.OrdenTransporteEntidad;

/**
 *
 * @author Jaime
 */
public class OrdenTransporteMapper {
    
    public OrdenTransporteDTO aDTO(OrdenTransporteEntidad ordenTransporte) {
        if (ordenTransporte == null) {
            return null;
        }
        return new OrdenTransporteDTO(ConvertidorId.aTexto(ordenTransporte.getId()), ordenTransporte.getFolio(),
                ordenTransporte.getFechaEmision(), ordenTransporte.getEstado(),
                ordenTransporte.getImporteAutorizado(), ordenTransporte.getCondicionesAcordadas());
    }

    public OrdenTransporteEntidad aEntidad(OrdenTransporteDTO dto) {
        if (dto == null) {
            return null;
        }
        OrdenTransporteEntidad orden = new OrdenTransporteEntidad();
        orden.setId(ConvertidorId.aObjectId(dto.getIdOrdenTransporte()));
        orden.setFolio(dto.getFolio());
        orden.setFechaEmision(dto.getFechaEmision());
        orden.setEstado(dto.getEstado());
        orden.setImporteAutorizado(dto.getImporteAutorizado());
        orden.setCondicionesAcordadas(dto.getCondicionesAcordadas());
        return orden;
    }
}
