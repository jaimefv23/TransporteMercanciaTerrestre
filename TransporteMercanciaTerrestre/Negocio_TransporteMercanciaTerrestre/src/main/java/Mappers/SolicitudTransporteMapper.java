/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTOS.MercanciaDTO;
import DTOS.SolicitudTransporteDTO;
import Entidades.MercanciaEntidad;
import Entidades.SolicitudTransporteEntidad;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jaime
 */
public class SolicitudTransporteMapper {
    
    private final ClienteMapper clienteMapper = new ClienteMapper();
    private final PuntoTrasladoMapper puntoMapper = new PuntoTrasladoMapper();
    private final MercanciaMapper mercanciaMapper = new MercanciaMapper();

    public SolicitudTransporteDTO aDTO(SolicitudTransporteEntidad solicitudTransporte) {
        if (solicitudTransporte == null) {
            return null;
        }
        SolicitudTransporteDTO dto = new SolicitudTransporteDTO();
        dto.setFolio(solicitudTransporte.getFolio());
        dto.setFechaCarga(solicitudTransporte.getFechaCarga());
        dto.setFechaEntrega(solicitudTransporte.getFechaEntrega());
        dto.setCondiciones(solicitudTransporte.getCondiciones());
        dto.setObservaciones(solicitudTransporte.getObservaciones());
        dto.setEstado(solicitudTransporte.getEstado());
        dto.setMotivoEstado(solicitudTransporte.getMotivoCancelacion());
        dto.setCliente(clienteMapper.aDTO(solicitudTransporte.getCliente()));
        dto.setOrigen(puntoMapper.aDTO(solicitudTransporte.getOrigen()));
        dto.setDestino(puntoMapper.aDTO(solicitudTransporte.getDestino()));
        List<MercanciaDTO> mercancias = new ArrayList<>();
        for (MercanciaEntidad m : solicitudTransporte.getMercancias()) {
            mercancias.add(mercanciaMapper.aDTO(m));
        }
        dto.setMercancias(mercancias);
        return dto;
    }

    public SolicitudTransporteEntidad aEntidad(SolicitudTransporteDTO dto) {
        if (dto == null) {
            return null;
        }
        SolicitudTransporteEntidad solicitud = new SolicitudTransporteEntidad();
        solicitud.setFolio(dto.getFolio());
        solicitud.setFechaCarga(dto.getFechaCarga());
        solicitud.setFechaEntrega(dto.getFechaEntrega());
        solicitud.setCondiciones(dto.getCondiciones());
        solicitud.setObservaciones(dto.getObservaciones());
        solicitud.setEstado(dto.getEstado());
        solicitud.setMotivoCancelacion(dto.getMotivoEstado());
        solicitud.setCliente(clienteMapper.aEntidad(dto.getCliente()));
        solicitud.setOrigen(puntoMapper.aEntidad(dto.getOrigen()));
        solicitud.setDestino(puntoMapper.aEntidad(dto.getDestino()));
        if (dto.getMercancias() != null) {
            for (MercanciaDTO m : dto.getMercancias()) {
                solicitud.getMercancias().add(mercanciaMapper.aEntidad(m));
            }
        }
        return solicitud;
    }

    public List<SolicitudTransporteDTO> aDTOLista(List<SolicitudTransporteEntidad> solicitudes) {
        List<SolicitudTransporteDTO> lista = new ArrayList<>();
        for (SolicitudTransporteEntidad s : solicitudes) {
            lista.add(aDTO(s));
        }
        return lista;
    }
}
