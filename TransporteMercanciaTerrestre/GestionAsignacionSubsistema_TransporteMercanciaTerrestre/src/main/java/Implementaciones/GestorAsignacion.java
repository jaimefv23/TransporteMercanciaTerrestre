/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implementaciones;

import BOs.FabricaBO;
import BOs.IAsignacionOrdenBO;
import BOs.IOrdenTransporteBO;
import DTOS.AsignacionOrdenDTO;
import DTOS.OperadorDTO;
import DTOS.OrdenTransporteDTO;
import DTOS.UnidadDTO;
import java.time.LocalDate;
import java.util.List;
import java.util.logging.Logger;
/**
 *
 * @author Jaime
 */
public class GestorAsignacion {
    
    private static final Logger LOG = Logger.getLogger(GestorAsignacion.class.getName());

    private static final String ESTADO_CREADA = "CREADA";
    private static final String ESTADO_ASIGNADA = "ASIGNADA";
    private static final String DISPONIBLE = "DISPONIBLE";

    private IOrdenTransporteBO ordenBO;
    private IAsignacionOrdenBO asignacionBO;

    public GestorAsignacion() {
        this.ordenBO = FabricaBO.crearOrdenTransporteBO();
        this.asignacionBO = FabricaBO.crearAsignacionOrdenBO();
    }

    public List<OrdenTransporteDTO> consultarOrdenesPendientes() {
        return ordenBO.consultarPorEstado(ESTADO_CREADA);
    }

    public AsignacionOrdenDTO asignarUnidad(OrdenTransporteDTO orden, UnidadDTO unidad) {
        if (orden == null || unidad == null) {
            throw new IllegalArgumentException("Orden/Unidad nulas");
        }
        if (orden.getTipoUnidad() == null || unidad.getTipoUnidad() == null
                || !orden.getTipoUnidad().getIdTipoUnidad().equals(unidad.getTipoUnidad().getIdTipoUnidad())) {
            throw new IllegalArgumentException("La unidad no es del tipo autorizado en la orden");
        }
        if (!DISPONIBLE.equals(unidad.getDisponibilidad())) {
            throw new IllegalArgumentException("La unidad no está disponible para la fecha de salida");
        }
        return crearAsignacion(orden, unidad);
    }

    public AsignacionOrdenDTO asignarOperador(AsignacionOrdenDTO asignacion, OperadorDTO operador) {
        if (asignacion == null || operador == null) {
            throw new IllegalArgumentException("Asignación/Operador nulos");
        }
        if (asignacion.getUnidad() == null) {
            throw new IllegalArgumentException("Primero se debe asignar una unidad");
        }
        if (!DISPONIBLE.equals(operador.getDisponibilidad())) {
            throw new IllegalArgumentException("El operador no está disponible para la fecha de salida");
        }
        agregarOperador(asignacion, operador);
        return asignacion;
    }

    public OrdenTransporteDTO registrarAsignacion(AsignacionOrdenDTO asignacion) {
        if (asignacion == null || asignacion.getUnidad() == null || asignacion.getOperador() == null) {
            throw new IllegalArgumentException("Asignación incompleta");
        }
        asignarFecha(asignacion);
        AsignacionOrdenDTO guardada = asignacionBO.guardar(asignacion);
        LOG.info("Asignación registrada: " + guardada.getIdAsignacion() + " - orden " + asignacion.getOrden().getFolio()
                + ", unidad " + asignacion.getUnidad().getNombre() + ", operador " + asignacion.getOperador().getNombre());

        asignarEstado(asignacion.getOrden(), ESTADO_ASIGNADA);
        OrdenTransporteDTO orden = ordenBO.actualizar(asignacion.getOrden());
        LOG.info("Orden " + orden.getFolio() + " pasa a estado " + orden.getEstado());
        return orden;
    }


    
    private AsignacionOrdenDTO crearAsignacion(OrdenTransporteDTO orden, UnidadDTO unidad) {
        AsignacionOrdenDTO asignacion = new AsignacionOrdenDTO();
        asignacion.setOrden(orden);
        asignacion.setUnidad(unidad);
        return asignacion;
    }

    private void agregarOperador(AsignacionOrdenDTO asignacion, OperadorDTO operador) {
        asignacion.setOperador(operador);
    }

    private void asignarFecha(AsignacionOrdenDTO asignacion) {
        asignacion.setFechaAsignacion(LocalDate.now());
    }

    private void asignarEstado(OrdenTransporteDTO orden, String estado) {
        orden.setEstado(estado);
    }
}
