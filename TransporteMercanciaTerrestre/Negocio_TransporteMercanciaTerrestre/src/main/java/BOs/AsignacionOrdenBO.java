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
import java.time.LocalDate;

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
        // la unidad y el operador quedan ocupados el día de salida de la orden
        LocalDate salida = entidad.getOrden().getFechaSalida();
        if (salida != null) {
            entidad.getUnidad().setFechaDisponibilidad(salida.plusDays(1));
            entidad.getOperador().setFechaDisponibilidad(salida.plusDays(1));
        }
        return mapper.aDTO(almacen.agregarAsignacion(entidad));
    }
    
    // CU-03: la asignación de la orden con ese folio
    @Override
    public AsignacionOrdenDTO consultarPorFolio(String folio) {
        for (AsignacionOrden a : almacen.getAsignaciones()) {
            if (a.getOrden() != null && a.getOrden().getFolio().equals(folio)) {
                // ADAPTADOR: Entidad -> DTO
                return mapper.aDTO(a);
            }
        }
        return null;
    }

    // CU-03: cambia la unidad/operador de la asignación guardada por los del almacén
    @Override
    public AsignacionOrdenDTO actualizar(AsignacionOrdenDTO asignacion) {
        if (asignacion == null) {
            throw new IllegalArgumentException("La asignación no puede ser nula");
        }
        for (AsignacionOrden existente : almacen.getAsignaciones()) {
            if (existente.getIdAsignacion().equals(asignacion.getIdAsignacion())) {
                // el que se va queda libre para esa fecha y el nuevo queda ocupado
                LocalDate salida = existente.getOrden().getFechaSalida();
                for (Unidad u : almacen.getUnidades()) {
                    if (u.getIdUnidad().equals(asignacion.getUnidad().getIdUnidad()) && u != existente.getUnidad()) {
                        existente.getUnidad().setFechaDisponibilidad(salida);
                        u.setFechaDisponibilidad(salida.plusDays(1));
                        existente.setUnidad(u);
                    }
                }
                for (Operador op : almacen.getOperadores()) {
                    if (op.getIdOperador().equals(asignacion.getOperador().getIdOperador()) && op != existente.getOperador()) {
                        existente.getOperador().setFechaDisponibilidad(salida);
                        op.setFechaDisponibilidad(salida.plusDays(1));
                        existente.setOperador(op);
                    }
                }
                return mapper.aDTO(existente);
            }
        }
        throw new IllegalArgumentException("No existe la asignación " + asignacion.getIdAsignacion());
    }
}
