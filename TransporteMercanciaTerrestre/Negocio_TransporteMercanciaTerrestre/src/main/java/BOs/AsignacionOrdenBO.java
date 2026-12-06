/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import Almacen.AlmacenTemporal;
import DTOS.AsignacionOrdenDTO;
import Entidades.AsignacionOrden;
import Entidades.Operador;
import Entidades.OrdenTransporte;
import Entidades.Unidad;
import Mappers.AsignacionOrdenMapper;

/**
 *
 * @author Jaime
 */
public class AsignacionOrdenBO implements IAsignacionOrdenBO {

    private final AlmacenTemporal almacen;
    private final AsignacionOrdenMapper mapper;

    AsignacionOrdenBO() {
        this.almacen = AlmacenTemporal.getInstancia();
        this.mapper = new AsignacionOrdenMapper();
    }

    @Override
    public AsignacionOrdenDTO guardar(AsignacionOrdenDTO asignacion) {
        if (asignacion == null) {
            throw new IllegalArgumentException("La asignación no puede ser nula");
        }
        AsignacionOrden entidad = mapper.aEntidad(asignacion);
        // se liga con la orden, unidad y operador que ya están en el almacén (no con copias)
        for (OrdenTransporte o : almacen.getOrdenes()) {
            if (o.getFolio().equals(entidad.getOrden().getFolio())) {
                entidad.setOrden(o);
            }
        }
        for (Unidad u : almacen.getUnidades()) {
            if (u.getIdUnidad().equals(entidad.getUnidad().getIdUnidad())) {
                entidad.setUnidad(u);
            }
        }
        for (Operador op : almacen.getOperadores()) {
            if (op.getIdOperador().equals(entidad.getOperador().getIdOperador())) {
                entidad.setOperador(op);
            }
        }
        return mapper.aDTO(almacen.agregarAsignacion(entidad));
    }
}
