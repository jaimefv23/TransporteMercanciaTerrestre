/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pantallas.CU03;

import Control.ControlMercanciaTerrestre;
import DTOS.AsignacionOrdenDTO;
import DTOS.CambioAsignacionDTO;
import java.util.List;

/**
 *
 * @author xRaid
 */
public class PantallaVerificacionActualizada extends PantallaVerificacion {
    
    public PantallaVerificacionActualizada(ControlMercanciaTerrestre control, AsignacionOrdenDTO asignacion,
            List<CambioAsignacionDTO> historial) {
        super(control, asignacion, historial, true);
    }
}
