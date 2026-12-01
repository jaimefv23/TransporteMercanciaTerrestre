/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;

import BOs.IMercanciaBO;
import BOs.ISolicitudTransporteBO;
import DTOS.ClienteDTO;
import DTOS.MercanciaDTO;
import DTOS.SolicitudTransporteDTO;
import BOs.FabricaBO;
import java.util.List;

import java.util.ArrayList;
import java.util.UUID;
import java.util.logging.Logger;

/**
 *
 * @author tolan
 */
    class GestorSolicitud {
        
    private static final Logger LOG = Logger.getLogger(GestorSolicitud.class.getName());
    
    private ISolicitudTransporteBO solicitudBO;
    private IMercanciaBO mercanciaBO;

    public GestorSolicitud() {
        this.solicitudBO = FabricaBO.crearSolicitudTransporteBO();
        this.mercanciaBO = FabricaBO.crearMercanciaBO();
    }

    public SolicitudTransporteDTO iniciarSolicitud(ClienteDTO cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente nulo");
        }
        String folio = solicitudBO.generarFolio();
        SolicitudTransporteDTO solicitud = crearSolicitud(folio, cliente, "EN_EVALUACION");
        LOG.info("Solicitud creada: " + folio + " para el cliente " + cliente.getNombre());
        return solicitud;
    }

    public List<SolicitudTransporteDTO> consultarSolicitudesPorCliente(String idCliente) {
        if (idCliente == null || idCliente.isBlank()) {
            return new ArrayList<>();
        }
        return solicitudBO.consultarPorCliente(idCliente);
    }

    public MercanciaDTO agregarMercancia(SolicitudTransporteDTO solicitud, MercanciaDTO mercancia) {
        if (solicitud == null || mercancia == null) {
            throw new IllegalArgumentException("Datos nulos");
        }
        if (vacio(mercancia.getNombre()) || mercancia.getCantidad() <= 0 || mercancia.getPeso() <= 0
                || mercancia.getLargo() <= 0 || mercancia.getAncho() <= 0 || mercancia.getAlto() <= 0) {
            LOG.warning("Mercancía rechazada en " + solicitud.getFolio() + ": datos incompletos o en cero");
            throw new IllegalArgumentException("Mercancía inválida");
        }
        asignarId(mercancia);
        if (vacio(mercancia.getCondicionesEsp()) || vacio(mercancia.getInfoAdicional())) {
            aplicarValoresPorDefecto(mercancia);
        }
        agregarALista(solicitud, mercancia);
        LOG.info("Mercancía agregada a " + solicitud.getFolio() + ": " + mercancia.getNombre()
                + " (" + mercancia.getCantidad() + " pzas, " + mercancia.getPeso() + " kg)");
        return mercancia;
    }

    public SolicitudTransporteDTO guardarSolicitud(SolicitudTransporteDTO solicitud) {
        if (solicitud == null) {
            throw new IllegalArgumentException("Solicitud nula");
        }
        SolicitudTransporteDTO guardada = solicitudBO.guardar(solicitud);
        LOG.info("Solicitud guardada: " + guardada.getFolio() + " (" + guardada.getMercancias().size()
                + " mercancía(s), estado " + guardada.getEstado() + ")");
        return guardada;
    }
    
   public SolicitudTransporteDTO marcarSolicitudGenerada(SolicitudTransporteDTO solicitud) {
        if (solicitud == null) {
            throw new IllegalArgumentException("Solicitud nula");
        }
        asignarEstado(solicitud, "GENERADA (Lista p/ Flota)");
        SolicitudTransporteDTO guardada = solicitudBO.guardar(solicitud);
        LOG.info("Solicitud " + guardada.getFolio() + " marcada como GENERADA");
        return guardada;
    }

    private void asignarEstado(SolicitudTransporteDTO solicitud, String estado) {
        solicitud.setEstado(estado);
    } 
     
    private SolicitudTransporteDTO crearSolicitud(String folio, ClienteDTO cliente, String estado) {
        SolicitudTransporteDTO solicitud = new SolicitudTransporteDTO();
        solicitud.setFolio(folio);
        solicitud.setCliente(cliente);
        solicitud.setEstado(estado);
        return solicitud;
    }

    private void asignarId(MercanciaDTO mercancia) {
        if (vacio(mercancia.getIdMercancia())) {
            mercancia.setIdMercancia("MER-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase());
        }
    }

    private void aplicarValoresPorDefecto(MercanciaDTO mercancia) {
        if (vacio(mercancia.getCondicionesEsp())) {
            mercancia.setCondicionesEsp("Ninguna");
        }
        if (vacio(mercancia.getInfoAdicional())) {
            mercancia.setInfoAdicional("N/A");
        }
    }

    private void agregarALista(SolicitudTransporteDTO solicitud, MercanciaDTO mercancia) {
        solicitud.getMercancias().add(mercancia);
    }

    private boolean vacio(String texto) {
        return texto == null || texto.isBlank();
    }
}
