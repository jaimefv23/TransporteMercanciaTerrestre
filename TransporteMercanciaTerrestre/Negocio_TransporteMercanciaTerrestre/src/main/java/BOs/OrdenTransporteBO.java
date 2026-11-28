/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import Almacen.AlmacenTemporal;
import DTOS.OrdenTransporteDTO;
import Entidades.OrdenTransporte;
import Entidades.SolicitudTransporte;
import Mappers.OrdenTransporteMapper;
import java.util.List;
import java.util.UUID;

/**
 *
 * @author xRaid
 */
public class OrdenTransporteBO implements IOrdenTransporteBO {
 
   private final AlmacenTemporal almacen;
    private final OrdenTransporteMapper mapper;

    OrdenTransporteBO() {
        this.almacen = AlmacenTemporal.getInstancia();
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
        OrdenTransporte entidad = mapper.aEntidad(orden);
        if (entidad.getFolio() == null || entidad.getFolio().isBlank()) {
            entidad.setFolio(generarFolio());
        }
        // la orden "OT-XXXX" atiende a la solicitud "SOL-XXXX"
        if (entidad.getIdOrdenTransporte() != null) {
            String folioSolicitud = entidad.getIdOrdenTransporte().replace("OT-", "SOL-");
            for (SolicitudTransporte s : almacen.getSolicitudes()) {
                if (folioSolicitud.equals(s.getFolio())) {
                    entidad.setSolicitud(s);
                }
            }
        }
        
        List<OrdenTransporte> ordenes = almacen.getOrdenes();
        for (int i = 0; i < ordenes.size(); i++) {
            if (ordenes.get(i).getFolio().equals(entidad.getFolio())) {
                entidad.setCotizacion(ordenes.get(i).getCotizacion());
                ordenes.set(i, entidad);
                return mapper.aDTO(entidad);
            }
        }
        ordenes.add(entidad);
        return mapper.aDTO(entidad);
    }
}
