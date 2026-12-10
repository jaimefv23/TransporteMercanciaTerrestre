/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import DTOS.CambioAsignacionDTO;
import java.util.List;

/**
 *
 * @author alex
 */
public interface ICambioAsignacionBO {
    
    public abstract CambioAsignacionDTO guardar(CambioAsignacionDTO cambio);

    public abstract List<CambioAsignacionDTO> consultarPorFolio(String folio);
    
}
