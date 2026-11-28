/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTOS.OrdenTransporteDTO;
import Entidades.OrdenTransporte;

/**
 *
 * @author Jaime
 */
public class OrdenTransporteMapper {
    
    public OrdenTransporteDTO aDTO(OrdenTransporte ordenTransporte) {
        if (ordenTransporte == null) {
            return null;
        }
        return new OrdenTransporteDTO(ordenTransporte.getIdOrdenTransporte(), ordenTransporte.getFolio(),
                ordenTransporte.getFechaEmision(), ordenTransporte.getEstado(),
                ordenTransporte.getImporteAutorizado(), ordenTransporte.getCondicionesAcordadas());
    }

    public OrdenTransporte aEntidad(OrdenTransporteDTO dto) {
        if (dto == null) {
            return null;
        }
        OrdenTransporte orden = new OrdenTransporte();
        orden.setIdOrdenTransporte(dto.getIdOrdenTransporte());
        orden.setFolio(dto.getFolio());
        orden.setFechaEmision(dto.getFechaEmision());
        orden.setEstado(dto.getEstado());
        orden.setImporteAutorizado(dto.getImporteAutorizado());
        orden.setCondicionesAcordadas(dto.getCondicionesAcordadas());
        return orden;
    }
}
