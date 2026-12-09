/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import DTOS.OrdenTransporteDTO;
import Entidades.OrdenTransporteEntidad;
import Entidades.SolicitudTransporteEntidad;
import Excepciones.PersistenciaException;
import Interfaces.IOrdenTransporteDAO;
import Interfaces.ISolicitudTransporteDAO;
import Mappers.OrdenTransporteMapper;
import java.util.UUID;
import org.bson.types.ObjectId;

/**
 *
 * @author xRaid
 */
public class OrdenTransporteBO implements IOrdenTransporteBO {

    private final IOrdenTransporteDAO ordenDAO;
    private final ISolicitudTransporteDAO solicitudDAO;
    private final OrdenTransporteMapper mapper;

    OrdenTransporteBO(IOrdenTransporteDAO ordenDAO, ISolicitudTransporteDAO solicitudDAO) {
        this.ordenDAO = ordenDAO;
        this.solicitudDAO = solicitudDAO;
        this.mapper = new OrdenTransporteMapper();
    }

    @Override
    public String generarFolio() {
        return "ORD-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }

    @Override
    public OrdenTransporteDTO guardar(OrdenTransporteDTO orden) {
        if (orden == null) {
            throw new IllegalArgumentException("La orden no puede ser nula");
        }
        OrdenTransporteEntidad entidad = mapper.aEntidad(orden);
        if (entidad.getFolio() == null || entidad.getFolio().isBlank()) {
            entidad.setFolio(generarFolio());
        }
        try {
            // la orden "OT-XXXX" atiende a la solicitud "SOL-XXXX"
            String idOrden = orden.getIdOrdenTransporte();
            if (idOrden != null && idOrden.startsWith("OT-")) {
                String folioSolicitud = idOrden.replace("OT-", "SOL-");
                SolicitudTransporteEntidad solicitud = solicitudDAO.obtenerPorFolio(folioSolicitud);
                if (solicitud != null) {
                    entidad.setSolicitud(solicitud);
                }
            }

            OrdenTransporteEntidad guardada = ordenDAO.obtenerPorFolio(entidad.getFolio());
            if (guardada != null) {
                entidad.setId(guardada.getId());
                entidad.setCotizacion(guardada.getCotizacion());
                ordenDAO.actualizar(entidad);
            } else {
                entidad.setId(new ObjectId());
                ordenDAO.guardar(entidad);
            }
        } catch (PersistenciaException ex) {
            System.err.println("Error al guardar Orden: " + ex.getMessage());
            throw new IllegalStateException("No se pudo guardar la orden de transporte", ex);
        }
        return mapper.aDTO(entidad);
    }
}
