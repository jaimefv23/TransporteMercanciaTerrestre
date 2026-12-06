/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implementaciones;

import BOs.FabricaBO;
import BOs.IOperadorBO;
import DTOS.OperadorDTO;
import DTOS.OrdenTransporteDTO;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
/**
 *
 * @author Jaime
 */
public class GestorOperadores {
    
    private IOperadorBO operadorBO;

    public GestorOperadores() {
        this.operadorBO = FabricaBO.crearOperadorBO();
    }

    public List<OperadorDTO> consultarOperadores(OrdenTransporteDTO orden) {
        LocalDate fechaSalida = orden != null ? orden.getFechaSalida() : null;
        List<OperadorDTO> operadores = operadorBO.consultarTodos();
        for (OperadorDTO operador : operadores) {
            calcularDisponibilidad(operador, fechaSalida);
        }
        return operadores;
    }

    // misma fecha = DISPONIBLE, antes = NO DISPONIBLE, después = DISPONIBLE EN N DÍAS
    private void calcularDisponibilidad(OperadorDTO operador, LocalDate fechaSalida) {
        LocalDate fecha = operador.getFechaDisponibilidad();
        if (fecha == null || fechaSalida == null || fecha.isBefore(fechaSalida)) {
            operador.setDisponibilidad("NO DISPONIBLE");
        } else if (fecha.isEqual(fechaSalida)) {
            operador.setDisponibilidad("DISPONIBLE");
        } else {
            long dias = ChronoUnit.DAYS.between(fechaSalida, fecha);
            operador.setDisponibilidad("DISPONIBLE EN " + dias + (dias == 1 ? " DÍA" : " DÍAS"));
        }
    }
}
