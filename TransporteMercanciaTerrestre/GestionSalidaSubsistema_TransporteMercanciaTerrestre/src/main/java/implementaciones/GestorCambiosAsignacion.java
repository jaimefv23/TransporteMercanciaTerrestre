/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;

import BOs.FabricaBO;
import BOs.IAsignacionOrdenBO;
import BOs.ICambioAsignacionBO;
import BOs.IOperadorBO;
import BOs.IUnidadBO;
import DTOS.AsignacionOrdenDTO;
import DTOS.CambioAsignacionDTO;
import DTOS.OperadorDTO;
import DTOS.OrdenTransporteDTO;
import DTOS.UnidadDTO;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author alex
 */
public class GestorCambiosAsignacion {
    
    private static final String DISPONIBLE = "DISPONIBLE";

    private final ICambioAsignacionBO cambioBO;
    private final IAsignacionOrdenBO asignacionBO;
    private final IOperadorBO operadorBO;
    private final IUnidadBO unidadBO;
    private List<OperadorDTO> operadores = new ArrayList<>();
    private List<UnidadDTO> unidades = new ArrayList<>();

    protected GestorCambiosAsignacion() {
        this.cambioBO = FabricaBO.crearCambioAsignacionBO();
        this.asignacionBO = FabricaBO.crearAsignacionOrdenBO();
        this.operadorBO = FabricaBO.crearOperadorBO();
        this.unidadBO = FabricaBO.crearUnidadBO();
    }

    protected List<CambioAsignacionDTO> consultarHistorialCambios(String folio) {
        return cambioBO.consultarPorFolio(folio);
    }

    // solo los operadores libres para la fecha de salida de la orden
    protected List<OperadorDTO> consultarOperadoresDisponibles(OrdenTransporteDTO orden) {
        operadores = new ArrayList<>();
        for (OperadorDTO operador : operadorBO.consultarTodos()) {
            calcularDisponibilidad(operador, orden.getFechaSalida());
            if (DISPONIBLE.equals(operador.getDisponibilidad())) {
                agregarALista(operador);
            }
        }
        return operadores;
    }

    // solo las unidades del tipo de la orden y libres para su fecha de salida
    protected List<UnidadDTO> consultarUnidadesDisponibles(OrdenTransporteDTO orden) {
        unidades = new ArrayList<>();
        for (UnidadDTO unidad : unidadBO.consultarPorTipo(orden.getTipoUnidad())) {
            calcularDisponibilidad(unidad, orden.getFechaSalida());
            if (DISPONIBLE.equals(unidad.getDisponibilidad())) {
                agregarALista(unidad);
            }
        }
        return unidades;
    }

    protected AsignacionOrdenDTO cambiarAsignacion(AsignacionOrdenDTO asignacion, OperadorDTO nuevoOperador,
            UnidadDTO nuevaUnidad, CambioAsignacionDTO datosCambio) {
        if (nuevoOperador == null && nuevaUnidad == null) {
            throw new IllegalArgumentException("Debe elegir un nuevo operador o unidad");
        }
        if (datosCambio == null || datosCambio.getMotivo() == null || datosCambio.getMotivo().isBlank()) {
            throw new IllegalArgumentException("Debe indicar el motivo del cambio");
        }
        if (nuevoOperador != null) {
            CambioAsignacionDTO cambio = armarCambio(datosCambio, "Operador",
                    asignacion.getOperador().getNombre(), nuevoOperador.getNombre());
            cambioBO.guardar(cambio);
            reemplazarOperador(asignacion, nuevoOperador);
        }
        if (nuevaUnidad != null) {
            CambioAsignacionDTO cambio = armarCambio(datosCambio, "Unidad",
                    asignacion.getUnidad().getNombre(), nuevaUnidad.getNombre());
            cambioBO.guardar(cambio);
            reemplazarUnidad(asignacion, nuevaUnidad);
        }
        return asignacionBO.actualizar(asignacion);
    }

    
    private void calcularDisponibilidad(OperadorDTO operador, LocalDate fechaSalida) {
        operador.setDisponibilidad(textoDisponibilidad(operador.getFechaDisponibilidad(), fechaSalida));
    }

    private void calcularDisponibilidad(UnidadDTO unidad, LocalDate fechaSalida) {
        unidad.setDisponibilidad(textoDisponibilidad(unidad.getFechaDisponibilidad(), fechaSalida));
    }

    private String textoDisponibilidad(LocalDate fecha, LocalDate fechaSalida) {
        if (fecha == null || fechaSalida == null || fecha.isBefore(fechaSalida)) {
            return "NO DISPONIBLE";
        }
        if (fecha.isEqual(fechaSalida)) {
            return DISPONIBLE;
        }
        long dias = ChronoUnit.DAYS.between(fechaSalida, fecha);
        return "DISPONIBLE EN " + dias + (dias == 1 ? " DÍA" : " DÍAS");
    }

    private void agregarALista(OperadorDTO operador) {
        operadores.add(operador);
    }

    private void agregarALista(UnidadDTO unidad) {
        unidades.add(unidad);
    }

    
    private CambioAsignacionDTO armarCambio(CambioAsignacionDTO datosCambio, String campo,
            String valorAnterior, String valorNuevo) {
        CambioAsignacionDTO cambio = new CambioAsignacionDTO();
        cambio.setFolioOrden(datosCambio.getFolioOrden());
        cambio.setCampo(campo);
        cambio.setValorAnterior(valorAnterior);
        cambio.setValorNuevo(valorNuevo);
        cambio.setMotivo(datosCambio.getMotivo());
        cambio.setObservaciones(datosCambio.getObservaciones());
        cambio.setRealizadoPor(datosCambio.getRealizadoPor());
        cambio.setFechaHora(LocalDateTime.now());
        return cambio;
    }

    private void reemplazarOperador(AsignacionOrdenDTO asignacion, OperadorDTO operador) {
        asignacion.setOperador(operador);
    }

    private void reemplazarUnidad(AsignacionOrdenDTO asignacion, UnidadDTO unidad) {
        asignacion.setUnidad(unidad);
    }
    
}
