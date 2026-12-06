/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTOS.AsignacionOrdenDTO;
import Entidades.AsignacionOrden;

/**
 *
 * @author Jaime
 */
public class AsignacionOrdenMapper {
    
    private final OrdenTransporteMapper ordenMapper = new OrdenTransporteMapper();
    private final UnidadMapper unidadMapper = new UnidadMapper();
    private final OperadorMapper operadorMapper = new OperadorMapper();

    public AsignacionOrdenDTO aDTO(AsignacionOrden asignacion) {
        if (asignacion == null) {
            return null;
        }
        AsignacionOrdenDTO dto = new AsignacionOrdenDTO();
        dto.setIdAsignacion(asignacion.getIdAsignacion());
        dto.setOrden(ordenMapper.aDTO(asignacion.getOrden()));
        dto.setUnidad(unidadMapper.aDTO(asignacion.getUnidad()));
        dto.setOperador(operadorMapper.aDTO(asignacion.getOperador()));
        dto.setFechaAsignacion(asignacion.getFechaAsignacion());
        return dto;
    }

    public AsignacionOrden aEntidad(AsignacionOrdenDTO dto) {
        if (dto == null) {
            return null;
        }
        AsignacionOrden asignacion = new AsignacionOrden();
        asignacion.setIdAsignacion(dto.getIdAsignacion());
        asignacion.setOrden(ordenMapper.aEntidad(dto.getOrden()));
        asignacion.setUnidad(unidadMapper.aEntidad(dto.getUnidad()));
        asignacion.setOperador(operadorMapper.aEntidad(dto.getOperador()));
        asignacion.setFechaAsignacion(dto.getFechaAsignacion());
        return asignacion;
    }
}
