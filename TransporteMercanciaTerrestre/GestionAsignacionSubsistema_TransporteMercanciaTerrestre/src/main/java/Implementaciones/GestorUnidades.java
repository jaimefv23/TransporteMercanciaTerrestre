/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implementaciones;

import BOs.FabricaBO;
import BOs.IUnidadBO;
import DTOS.OrdenTransporteDTO;
import DTOS.UnidadDTO;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 *
 * @author Jaime
 */
public class GestorUnidades {
    private IUnidadBO unidadBO;

    public GestorUnidades() {
        this.unidadBO = FabricaBO.crearUnidadBO();
    }

    public List<UnidadDTO> consultarUnidades(OrdenTransporteDTO orden) {
        if (orden == null || orden.getTipoUnidad() == null) {
            throw new IllegalArgumentException("La orden no tiene un tipo de unidad autorizado");
        }
        List<UnidadDTO> unidades = unidadBO.consultarPorTipo(orden.getTipoUnidad());
        for (UnidadDTO unidad : unidades) {
            calcularDisponibilidad(unidad, orden.getFechaSalida());
        }
        return unidades;
    }

    // misma fecha = DISPONIBLE, antes = NO DISPONIBLE, después = DISPONIBLE EN N DÍAS
    private void calcularDisponibilidad(UnidadDTO unidad, LocalDate fechaSalida) {
        LocalDate fecha = unidad.getFechaDisponibilidad();
        if (fecha == null || fechaSalida == null || fecha.isBefore(fechaSalida)) {
            unidad.setDisponibilidad("NO DISPONIBLE");
        } else if (fecha.isEqual(fechaSalida)) {
            unidad.setDisponibilidad("DISPONIBLE");
        } else {
            long dias = ChronoUnit.DAYS.between(fechaSalida, fecha);
            unidad.setDisponibilidad("DISPONIBLE EN " + dias + (dias == 1 ? " DÍA" : " DÍAS"));
        }
    }
}
