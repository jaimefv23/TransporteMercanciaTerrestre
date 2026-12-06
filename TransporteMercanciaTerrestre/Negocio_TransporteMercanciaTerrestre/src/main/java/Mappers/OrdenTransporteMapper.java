/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTOS.OrdenTransporteDTO;
import Entidades.OrdenTransporte;
import java.util.ArrayList;

/**
 *
 * @author Jaime
 */
public class OrdenTransporteMapper {

    private final TipoUnidadMapper tipoUnidadMapper = new TipoUnidadMapper();

    public OrdenTransporteDTO aDTO(OrdenTransporte ordenTransporte) {
        if (ordenTransporte == null) {
            return null;
        }
        OrdenTransporteDTO dto = new OrdenTransporteDTO(ordenTransporte.getIdOrdenTransporte(), ordenTransporte.getFolio(),
                ordenTransporte.getFechaEmision(), ordenTransporte.getEstado(),
                ordenTransporte.getImporteAutorizado(), ordenTransporte.getCondicionesAcordadas());
        dto.setFechaSalida(ordenTransporte.getFechaSalida());
        dto.setCliente(ordenTransporte.getCliente());
        dto.setOrigen(ordenTransporte.getOrigen());
        dto.setDestino(ordenTransporte.getDestino());
        dto.setMercancia(ordenTransporte.getMercancia());
        dto.setTiempoEstimado(ordenTransporte.getTiempoEstimado());
        dto.setRuta(ordenTransporte.getRuta());
        if (ordenTransporte.getServicios() != null) {
            dto.setServicios(new ArrayList<>(ordenTransporte.getServicios()));
        }
        if (ordenTransporte.getTipoUnidad() != null) {
            dto.setTipoUnidad(tipoUnidadMapper.aDTO(ordenTransporte.getTipoUnidad()));
        }
        return dto;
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
        orden.setFechaSalida(dto.getFechaSalida());
        orden.setCliente(dto.getCliente());
        orden.setOrigen(dto.getOrigen());
        orden.setDestino(dto.getDestino());
        orden.setMercancia(dto.getMercancia());
        orden.setTiempoEstimado(dto.getTiempoEstimado());
        orden.setRuta(dto.getRuta());
        if (dto.getServicios() != null) {
            orden.setServicios(new ArrayList<>(dto.getServicios()));
        }
        if (dto.getTipoUnidad() != null) {
            orden.setTipoUnidad(tipoUnidadMapper.aEntidad(dto.getTipoUnidad()));
        }
        return orden;
    }
}
