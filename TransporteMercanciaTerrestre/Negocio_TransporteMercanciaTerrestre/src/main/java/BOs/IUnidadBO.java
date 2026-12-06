/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import DTOS.TipoUnidadDTO;
import DTOS.UnidadDTO;
import java.util.List;

/**
 *
 * @author Jaime
 */
public interface IUnidadBO {
    
    // búsqueda ya filtrada, no buscamos los 1000 camiones :(
    public abstract List<UnidadDTO> consultarPorTipo(TipoUnidadDTO tipoUnidad);
}
