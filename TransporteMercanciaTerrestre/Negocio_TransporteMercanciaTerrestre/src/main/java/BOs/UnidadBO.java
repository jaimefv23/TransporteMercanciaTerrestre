/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import Almacen.AlmacenTemporal;
import DTOS.TipoUnidadDTO;
import DTOS.UnidadDTO;
import Entidades.Unidad;
import Mappers.UnidadMapper;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jaime
 */
public class UnidadBO implements IUnidadBO {

    private final AlmacenTemporal almacen;
    private final UnidadMapper mapper;

    UnidadBO() {
        this.almacen = AlmacenTemporal.getInstancia();
        this.mapper = new UnidadMapper();
    }

    @Override
    public List<UnidadDTO> consultarPorTipo(TipoUnidadDTO tipoUnidad) {
        List<Unidad> resultado = new ArrayList<>();
        if (tipoUnidad == null) {
            return mapper.aDTOLista(resultado);
        }
      
        for (Unidad u : almacen.getUnidades()) {
            if (u.getTipoUnidad() != null && tipoUnidad.getIdTipoUnidad().equals(u.getTipoUnidad().getIdTipoUnidad())) {
                resultado.add(u);
            }
        }
        return mapper.aDTOLista(resultado);
    }
    
}
