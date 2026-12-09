/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import DTOS.TipoUnidadDTO;
import Entidades.TipoUnidadEntidad;
import Excepciones.PersistenciaException;
import Interfaces.ITipoUnidadDAO;
import Mappers.TipoUnidadMapper;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jaime
 */
public class TipoUnidadBO implements ITipoUnidadBO {

    private final ITipoUnidadDAO tipoUnidadDAO;
    private final TipoUnidadMapper mapper;

    TipoUnidadBO(ITipoUnidadDAO tipoUnidadDAO) {
        this.tipoUnidadDAO = tipoUnidadDAO;
        this.mapper = new TipoUnidadMapper();
    }

    @Override
    public List<TipoUnidadDTO> consultarTodos() {
        return mapper.aDTOLista(obtenerTodos());
    }

    @Override
    public TipoUnidadDTO consultarPorNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return null;
        }
        for (TipoUnidadEntidad t : obtenerTodos()) {
            if (t.getNombre().equalsIgnoreCase(nombre.trim())) {
                return mapper.aDTO(t);
            }
        }
        return null;
    }


     // regresa los tipos de unidad que aguantan el peso y el volumen. si las condiciones piden control de temperatura, solo regresa unidades refrigeradas y asíi.

    @Override
    public List<TipoUnidadDTO> consultarCompatibles(double pesoTotal, double volumenTotal, String condiciones) {
        boolean requiereFrio = condiciones != null && condiciones.toLowerCase().contains("temperatura");
        List<TipoUnidadEntidad> compatibles = new ArrayList<>();
        for (TipoUnidadEntidad t : obtenerTodos()) {
            boolean capacidad = t.getCapacidadCarga() >= pesoTotal && t.getCapacidadVolumen() >= volumenTotal;
            boolean frio = !requiereFrio || (t.getCondicionEspecial() != null
                    && t.getCondicionEspecial().toLowerCase().contains("temperatura"));
            if (capacidad && frio) {
                compatibles.add(t);
            }
        }
        return mapper.aDTOLista(compatibles);
    }

    private List<TipoUnidadEntidad> obtenerTodos() {
        try {
            return tipoUnidadDAO.obtenerTodos();
        } catch (PersistenciaException ex) {
            System.err.println("Error al encontrar Tipos de unidad: " + ex.getMessage());
            throw new IllegalStateException("No se pudieron consultar los tipos de unidad", ex);
        }
    }

}
