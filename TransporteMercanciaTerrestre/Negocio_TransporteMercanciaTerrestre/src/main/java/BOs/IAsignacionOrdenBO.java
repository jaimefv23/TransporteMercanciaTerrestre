/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package BOs;

import DTOS.AsignacionOrdenDTO;

/**
 *
 * @author Jaime
 */
public interface IAsignacionOrdenBO {
    
    public abstract AsignacionOrdenDTO guardar(AsignacionOrdenDTO asignacion);
    
    // CU-03
    public abstract AsignacionOrdenDTO consultarPorFolio(String folio);

    public abstract AsignacionOrdenDTO actualizar(AsignacionOrdenDTO asignacion);
}
