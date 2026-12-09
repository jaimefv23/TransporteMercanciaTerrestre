/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import DTOS.SolicitudTransporteDTO;
import Entidades.ClienteEntidad;
import Entidades.SolicitudTransporteEntidad;
import Excepciones.PersistenciaException;
import Interfaces.IClienteDAO;
import Interfaces.ISolicitudTransporteDAO;
import Mappers.ConvertidorId;
import Mappers.SolicitudTransporteMapper;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.bson.types.ObjectId;

/**
 *
 * @author Jaime
 */
public class SolicitudTransporteBO implements ISolicitudTransporteBO {

    private final ISolicitudTransporteDAO solicitudDAO;
    private final IClienteDAO clienteDAO;
    private final SolicitudTransporteMapper mapper;

    SolicitudTransporteBO(ISolicitudTransporteDAO solicitudDAO, IClienteDAO clienteDAO) {
        this.solicitudDAO = solicitudDAO;
        this.clienteDAO = clienteDAO;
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
        SolicitudTransporteEntidad entidad = mapper.aEntidad(solicitud);
        if (entidad.getFolio() == null || entidad.getFolio().isBlank()) {
            entidad.setFolio(generarFolio());
        }
        try {
            if (entidad.getCliente() != null && entidad.getCliente().getId() != null) {
                ClienteEntidad guardado = clienteDAO.obtenerPorId(entidad.getCliente().getId());
                if (guardado != null) {
                    entidad.setCliente(guardado);
                }
            }

            SolicitudTransporteEntidad guardada = solicitudDAO.obtenerPorFolio(entidad.getFolio());
            if (guardada != null) {
                entidad.setId(guardada.getId());
                entidad.setFechaRegistro(guardada.getFechaRegistro());
                entidad.setPropuesta(guardada.getPropuesta());
                solicitudDAO.actualizar(entidad);
            } else {
                entidad.setId(new ObjectId());
                entidad.setFechaRegistro(LocalDate.now());
                solicitudDAO.guardar(entidad);
            }
        } catch (PersistenciaException ex) {
            System.err.println("Error al guardar Solicitud: " + ex.getMessage());
            throw new IllegalStateException("No se pudo guardar la solicitud", ex);
        }
        return mapper.aDTO(entidad);
    }

    @Override
    public List<SolicitudTransporteDTO> consultarPorCliente(String idCliente) {
        ObjectId id = ConvertidorId.aObjectId(idCliente);
        if (id == null) {
            return new ArrayList<>();
        }
        try {
            return mapper.aDTOLista(solicitudDAO.obtenerPorCliente(id));
        } catch (PersistenciaException ex) {
            System.err.println("Error al encontrar Solicitudes: " + ex.getMessage());
            throw new IllegalStateException("No se pudieron consultar las solicitudes del cliente", ex);
        }
    }

}
