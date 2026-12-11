/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;

import BOs.FabricaBO;
import BOs.IAsignacionOrdenBO;
import BOs.IOrdenTransporteBO;
import BOs.IRegistroSalidaBO;
import DTOS.AsignacionOrdenDTO;
import DTOS.OrdenTransporteDTO;
import DTOS.RegistroSalidaDTO;
import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author alex
 */
public class GestorSalidas {
    
    private static final String ESTADO_ASIGNADA = "ASIGNADA";
    private static final String ESTADO_EN_CAMINO = "EN_CAMINO";

    private final IOrdenTransporteBO ordenBO;
    private final IAsignacionOrdenBO asignacionBO;
    private final IRegistroSalidaBO registroSalidaBO;

    protected GestorSalidas() {
        this.ordenBO = FabricaBO.crearOrdenTransporteBO();
        this.asignacionBO = FabricaBO.crearAsignacionOrdenBO();
        this.registroSalidaBO = FabricaBO.crearRegistroSalidaBO();
    }

    
    protected List<OrdenTransporteDTO> consultarOrdenesListas() {
        return ordenBO.consultarPorEstado(ESTADO_ASIGNADA);
    }

    protected AsignacionOrdenDTO consultarAsignacion(String folio) {
        return asignacionBO.consultarPorFolio(folio);
    }

    protected RegistroSalidaDTO registrarSalida(RegistroSalidaDTO registro) {
        if (!validarChecklist(registro)) {
            throw new IllegalArgumentException("Debe verificar toda la información antes de registrar la salida");
        }
        asignarFechaSalida(registro);
        RegistroSalidaDTO guardado = registroSalidaBO.guardar(registro);
        OrdenTransporteDTO orden = guardado.getAsignacion().getOrden();
        asignarEstado(orden, ESTADO_EN_CAMINO);
        ordenBO.actualizar(orden);
        return guardado;
    }

   
    private boolean validarChecklist(RegistroSalidaDTO registro) {
        return registro != null
                && registro.isMercanciaCoincide()
                && registro.isCantidadCorrecta()
                && registro.isCondicionesVerificadas()
                && registro.isOperadorPresente()
                && registro.isUnidadCorrecta()
                && registro.isMercanciaCargada();
    }

    private void asignarFechaSalida(RegistroSalidaDTO registro) {
        registro.setFechaSalida(LocalDateTime.now());
    }

    private void asignarEstado(OrdenTransporteDTO orden, String estado) {
        orden.setEstado(estado);
    }
    
}
