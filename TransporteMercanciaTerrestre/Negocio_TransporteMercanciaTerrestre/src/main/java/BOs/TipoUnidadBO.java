/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import Almacen.AlmacenTemporal;
import DTOS.TipoUnidadDTO;
import Entidades.TipoUnidad;
import Mappers.TipoUnidadMapper;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jaime
 */
public class TipoUnidadBO implements ITipoUnidadBO {
    
    private final AlmacenTemporal almacen;
    private final TipoUnidadMapper mapper;

    TipoUnidadBO() {
        this.almacen = AlmacenTemporal.getInstancia();
        this.mapper = new TipoUnidadMapper();
    }

    @Override
    public List<TipoUnidadDTO> consultarTodos() {
        return mapper.aDTOLista(almacen.getTiposUnidad());
    }

    @Override
    public TipoUnidadDTO consultarPorNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return null;
        }
        for (TipoUnidad t : almacen.getTiposUnidad()) {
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
        List<TipoUnidad> compatibles = new ArrayList<>();
        for (TipoUnidad t : almacen.getTiposUnidad()) {
            boolean capacidad = t.getCapacidadCarga() >= pesoTotal && t.getCapacidadVolumen() >= volumenTotal;
            boolean frio = !requiereFrio || (t.getCondicionEspecial() != null
                    && t.getCondicionEspecial().toLowerCase().contains("temperatura"));
            if (capacidad && frio) {
                compatibles.add(t);
            }
        }
        return mapper.aDTOLista(compatibles);
    }

}
