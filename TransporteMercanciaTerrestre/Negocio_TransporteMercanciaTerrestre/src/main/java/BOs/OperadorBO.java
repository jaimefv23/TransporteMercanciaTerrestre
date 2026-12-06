/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import Almacen.AlmacenTemporal;
import DTOS.OperadorDTO;
import Mappers.OperadorMapper;
import java.util.List;

/**
 *
 * @author Jaime
 */
public class OperadorBO implements IOperadorBO{
    
    private final AlmacenTemporal almacen;
    private final OperadorMapper mapper;

    OperadorBO() {
        this.almacen = AlmacenTemporal.getInstancia();
        this.mapper = new OperadorMapper();
    }

    @Override
    public List<OperadorDTO> consultarTodos() {
        return mapper.aDTOLista(almacen.getOperadores());
    }
}
