/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import Almacen.AlmacenTemporal;
import DTOS.SolicitudTransporteDTO;
import Entidades.Cliente;
import Entidades.SolicitudTransporte;
import Mappers.SolicitudTransporteMapper;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 *
 * @author Jaime
 */
public class SolicitudTransporteBO implements ISolicitudTransporteBO {

    private final AlmacenTemporal almacen;
    private final SolicitudTransporteMapper mapper;

    SolicitudTransporteBO() {
        this.almacen = AlmacenTemporal.getInstancia();
        this.mapper = new SolicitudTransporteMapper();
    }

    @Override
    public String generarFolio() {
        return "SOL-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }

    @Override
    public SolicitudTransporteDTO guardar(SolicitudTransporteDTO solicitud) {
        if (solicitud == null) {
            throw new IllegalArgumentException("La solicitud no puede ser nula");
        }
        SolicitudTransporte entidad = mapper.aEntidad(solicitud);
        if (entidad.getFolio() == null || entidad.getFolio().isBlank()) {
            entidad.setFolio(generarFolio());
        }
        
        if (entidad.getCliente() != null) {
            for (Cliente c : almacen.getClientes()) {
                if (c.getIdCliente().equals(entidad.getCliente().getIdCliente())) {
                    entidad.setCliente(c);
                }
            }
        }
        List<SolicitudTransporte> solicitudes = almacen.getSolicitudes();
        for (int i = 0; i < solicitudes.size(); i++) {
            SolicitudTransporte guardada = solicitudes.get(i);
            if (guardada.getFolio().equals(entidad.getFolio())) {
                entidad.setFechaRegistro(guardada.getFechaRegistro());
                entidad.setPropuesta(guardada.getPropuesta());
                solicitudes.set(i, entidad);
                return mapper.aDTO(entidad);
            }
        }
        entidad.setFechaRegistro(LocalDate.now());
        solicitudes.add(entidad);
        return mapper.aDTO(entidad);
    }

    @Override
    public List<SolicitudTransporteDTO> consultarPorCliente(String idCliente) {
        List<SolicitudTransporte> resultado = new ArrayList<>();
        if (idCliente == null || idCliente.isBlank()) {
            return new ArrayList<>();
        }
        for (SolicitudTransporte s : almacen.getSolicitudes()) {
            if (s.getCliente() != null && idCliente.equals(s.getCliente().getIdCliente())) {
                resultado.add(s);
            }
        }
        return mapper.aDTOLista(resultado);
    }

}
