/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import Almacen.AlmacenTemporal;
import DTOS.CambioAsignacionDTO;
import Entidades.CambioAsignacion;
import Entidades.OrdenTransporte;
import Mappers.CambioAsignacionMapper;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author alex
 */
public class CambioAsignacionBO implements ICambioAsignacionBO{
    
    private final AlmacenTemporal almacen;
    private final CambioAsignacionMapper mapper;

    CambioAsignacionBO() {
        this.almacen = AlmacenTemporal.getInstancia();
        this.mapper = new CambioAsignacionMapper();
    }

    @Override
    public CambioAsignacionDTO guardar(CambioAsignacionDTO cambio) {
        if (cambio == null) {
            throw new IllegalArgumentException("El cambio no puede ser nulo");
        }
       
        CambioAsignacion entidad = mapper.aEntidad(cambio);

        for (OrdenTransporte o : almacen.getOrdenes()) {
            if (o.getFolio().equals(cambio.getFolioOrden())) {
                entidad.setOrden(o);
            }
        }
        
        return mapper.aDTO(almacen.agregarCambioAsignacion(entidad));
    }

    @Override
    public List<CambioAsignacionDTO> consultarPorFolio(String folio) {
        List<CambioAsignacion> resultado = new ArrayList<>();
        for (CambioAsignacion c : almacen.getCambiosAsignacion()) {
            if (c.getOrden() != null && c.getOrden().getFolio().equals(folio)) {
                resultado.add(c);
            }
        }
        
        return mapper.aDTOLista(resultado);
    }
}
