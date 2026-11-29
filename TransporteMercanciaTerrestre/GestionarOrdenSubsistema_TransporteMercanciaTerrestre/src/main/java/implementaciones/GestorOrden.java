/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;

import BOs.FabricaBO;
import BOs.IOrdenTransporteBO;
import DTOS.CotizacionDTO;
import DTOS.DecisionClienteDTO;
import DTOS.OrdenTransporteDTO;
import DTOS.PropuestaOperativaDTO;
import DTOS.SolicitudTransporteDTO;
import java.time.LocalDate;
import java.util.UUID;

/**
 *
 * @author tolan
 */
public class GestorOrden {

    private IOrdenTransporteBO ordenBO;

    // condiciones de la orden en curso
    private String condiciones;

    public GestorOrden() {
        this.ordenBO = FabricaBO.crearOrdenTransporteBO();
    }

    public OrdenTransporteDTO registrarOrden(String tipoDecision, String observaciones, SolicitudTransporteDTO solicitud, CotizacionDTO cotizacion) {
        if (tipoDecision == null || tipoDecision.isBlank()) {
            throw new IllegalArgumentException("Tipo de decisión inválido");
        }
        DecisionClienteDTO decision = crearDecision(tipoDecision, observaciones);
        if (decision.getFechaDecision() == null) {
            asignarFecha(decision);
        }
        if (solicitud == null || cotizacion == null || solicitud.getPropuesta() == null) {
            throw new IllegalArgumentException("Datos incompletos");
        }
        armarCondiciones(solicitud);
        if (solicitud.getPropuesta().isRequiereSeguroCarga()) {
            agregarSeguroCarga(condiciones);
        }
        OrdenTransporteDTO orden = crearOrden(solicitud, cotizacion, decision, solicitud.getFolio());
        return ordenBO.guardar(orden);
    }

    private DecisionClienteDTO crearDecision(String tipoDecision, String observaciones) {
        DecisionClienteDTO decision = new DecisionClienteDTO();
        decision.setIdDecision("DEC-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase());
        decision.setTipoDecision(tipoDecision.trim());
        decision.setObservaciones(observaciones);
        return decision;
    }

    private void asignarFecha(DecisionClienteDTO decision) {
        decision.setFechaDecision(LocalDate.now());
    }

    private void armarCondiciones(SolicitudTransporteDTO solicitud) {
        PropuestaOperativaDTO propuesta = solicitud.getPropuesta();
        String unidad = propuesta.getTipoUnidadSugerida() != null ? propuesta.getTipoUnidadSugerida().getNombre() : "Sin unidad";
        condiciones = "Ruta " + propuesta.getRutaSeleccionada().getNombre() + " | " + unidad;
    }

    private void agregarSeguroCarga(String condicionesActuales) {
        condiciones = condicionesActuales + " | Con seguro de carga";
    }

    private OrdenTransporteDTO crearOrden(SolicitudTransporteDTO solicitud, CotizacionDTO cotizacion, DecisionClienteDTO decision, String folioSolicitud) {
        String numero = folioSolicitud.replace("SOL-", "");
        OrdenTransporteDTO orden = new OrdenTransporteDTO();
        orden.setIdOrdenTransporte("OT-" + numero);
        orden.setFolio("ORD-" + numero);
        orden.setFechaEmision(decision.getFechaDecision());
        orden.setEstado("GENERADA (Lista p/ Flota)");
        orden.setImporteAutorizado(cotizacion.getTotal());
        String obs = decision.getObservaciones();
        orden.setCondicionesAcordadas(obs == null || obs.isBlank() ? condiciones : condiciones + " | " + obs.trim());
        return orden;
    }
}
