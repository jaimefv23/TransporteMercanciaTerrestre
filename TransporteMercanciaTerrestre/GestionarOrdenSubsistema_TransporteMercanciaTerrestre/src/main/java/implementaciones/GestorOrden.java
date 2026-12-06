/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;

import BOs.FabricaBO;
import BOs.IOrdenTransporteBO;
import DTOS.ClienteDTO;
import DTOS.CotizacionDTO;
import DTOS.DecisionClienteDTO;
import DTOS.MercanciaDTO;
import DTOS.OrdenTransporteDTO;
import DTOS.PropuestaOperativaDTO;
import DTOS.SolicitudTransporteDTO;
import DTOSInfraestructura.CorreoDTOInfraestructura;
import Implementaciones.SubsistemaNotificacion;
import Interfaces.ISubsistemaNotificacion;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.logging.Logger;

/**
 *
 * @author tolan
 */
    class GestorOrden {
        
    private static final Logger LOG = Logger.getLogger(GestorOrden.class.getName());    

    private IOrdenTransporteBO ordenBO;
    private ISubsistemaNotificacion subsistemaNotificacion;

    // condiciones de la orden en curso
    private String condiciones;

    public GestorOrden() {
        this.ordenBO = FabricaBO.crearOrdenTransporteBO();
        this.subsistemaNotificacion = new SubsistemaNotificacion();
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
        LOG.info("Orden creada: " + orden.getFolio() + " a partir de la solicitud " + solicitud.getFolio()
                + " (decisión " + decision.getTipoDecision() + ")");
        orden = ordenBO.guardar(orden);
        LOG.info("Orden guardada: " + orden.getFolio() + ", importe autorizado $"
                + String.format("%,.2f", orden.getImporteAutorizado()) + " MXN");

        ClienteDTO cliente = solicitud.getCliente();
        if (cliente != null && cliente.getCorreo() != null && !cliente.getCorreo().isBlank()) {
            CorreoDTOInfraestructura correo = armarCorreo(orden, cliente);
            boolean enviado = subsistemaNotificacion.enviarCorreo(correo);
            if (enviado) {
                LOG.info("Correo de la orden " + orden.getFolio() + " enviado a " + cliente.getCorreo());
            } else {
                LOG.warning("No se pudo enviar el correo de la orden " + orden.getFolio() + " a " + cliente.getCorreo());
            }
        } else {
            LOG.warning("La orden " + orden.getFolio() + " no se notificó: el cliente no tiene correo");
        }
        return orden;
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
        orden.setEstado("CREADA");
        orden.setImporteAutorizado(cotizacion.getTotal());
        String obs = decision.getObservaciones();
        orden.setCondicionesAcordadas(obs == null || obs.isBlank() ? condiciones : condiciones + " | " + obs.trim());
        completarDatosOrden(orden, solicitud);
        return orden;
    }
    
     private CorreoDTOInfraestructura armarCorreo(OrdenTransporteDTO orden, ClienteDTO cliente) {
        String asunto = "Orden de transporte " + orden.getFolio();
        String mensaje = "Hola " + cliente.getNombre() + ",\n\n"
                + "Tu orden de transporte quedó registrada.\n\n"
                + "Folio: " + orden.getFolio() + "\n"
                + "Fecha de emisión: " + orden.getFechaEmision() + "\n"
                + "Condiciones: " + orden.getCondicionesAcordadas() + "\n"
                + String.format(Locale.US, "Importe autorizado: $%,.2f MXN%n", orden.getImporteAutorizado())
                + "\nTransporte Terrestre de Mercancías";
        return new CorreoDTOInfraestructura(cliente.getCorreo(), asunto, mensaje);
    }
     
     private void completarDatosOrden(OrdenTransporteDTO orden, SolicitudTransporteDTO solicitud) {
        PropuestaOperativaDTO propuesta = solicitud.getPropuesta();
        orden.setFechaSalida(solicitud.getFechaCarga());
        orden.setTipoUnidad(propuesta.getTipoUnidadSugerida());
        orden.setCliente(solicitud.getCliente() != null ? solicitud.getCliente().getNombre() : "");
        orden.setOrigen(solicitud.getOrigen() != null ? solicitud.getOrigen().getCiudad() : "");
        orden.setDestino(solicitud.getDestino() != null ? solicitud.getDestino().getCiudad() : "");
        orden.setMercancia(armarMercancia(solicitud));
        orden.setTiempoEstimado(propuesta.getTiempoEstimado());
        orden.setRuta(propuesta.getRutaSeleccionada() != null ? "Ruta " + propuesta.getRutaSeleccionada().getNombre() : "");
        orden.setServicios(armarServicios(propuesta));
    }

    private String armarMercancia(SolicitudTransporteDTO solicitud) {
        List<String> nombres = new ArrayList<>();
        for (MercanciaDTO m : solicitud.getMercancias()) {
            nombres.add(m.getNombre());
        }
        return String.join(", ", nombres);
    }

    private List<String> armarServicios(PropuestaOperativaDTO propuesta) {
        List<String> servicios = new ArrayList<>();
        servicios.add("Traslado Base");
        servicios.add("Maniobra Especial de Carga");
        if (propuesta.isRequiereSeguroCarga()) {
            servicios.add("Seguro Adicional de Carga");
        }
        return servicios;
    }
}
