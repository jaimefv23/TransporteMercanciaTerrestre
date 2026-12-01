/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;

import BOs.IPropuestaOperativaBO;
import BOs.ITipoUnidadBO;
import DTOS.PropuestaOperativaDTO;
import DTOS.RutaDTO;
import DTOS.SolicitudTransporteDTO;
import DTOS.TipoUnidadDTO;
import BOs.FabricaBO;
import DTOS.PuntoTrasladoDTO;
import DTOSInfraestructura.RutaDTOInfraestructura;
import Interfaces.ISubsistemaRutas;
import Implementaciones.SubsistemaRutas;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;

/**
 *
 * @author tolan
 */
    class GestorPropuestaOperativa {
        
    private static final Logger LOG = Logger.getLogger(GestorPropuestaOperativa.class.getName());
    
    public static final String ESTADO_PROPUESTA = "PROPUESTA";

    private final ITipoUnidadBO tipoUnidadBO;
    private final IPropuestaOperativaBO propuestaBO;
    private final ISubsistemaRutas subsistemaRutas;

    public GestorPropuestaOperativa() {
        this.tipoUnidadBO = FabricaBO.crearTipoUnidadBO();
        this.propuestaBO = FabricaBO.crearPropuestaOperativaBO();
        this.subsistemaRutas = new SubsistemaRutas();
    }

    public List<TipoUnidadDTO> consultarTiposUnidad() {
        return tipoUnidadBO.consultarTodos();
    }

    public TipoUnidadDTO consultarTipoUnidadPorNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return null;
        }
        return tipoUnidadBO.consultarPorNombre(normalizarNombre(nombre.trim()));
    }

    public List<RutaDTO> obtenerRutas(SolicitudTransporteDTO solicitud) {
        RutaDTOInfraestructura rutaInfra = crearRutaInfraestructura(
                ciudad(solicitud.getOrigen()), ciudad(solicitud.getDestino()), null);
        List<RutaDTOInfraestructura> rutasInfra = subsistemaRutas.consultarRutas(rutaInfra);
        List<RutaDTO> rutas = new ArrayList<>();
        for (RutaDTOInfraestructura r : rutasInfra) {
            rutas.add(convertirARutaDTO(r));
        }
        LOG.info("Rutas obtenidas para " + solicitud.getFolio() + ": " + rutas.size() + " ruta(s)");
        return rutas;
    }

    public SolicitudTransporteDTO generarPropuesta(SolicitudTransporteDTO solicitud, String ruta, TipoUnidadDTO tipoUnidad, boolean requiereSeguroCarga) {
        if (solicitud == null || tipoUnidad == null) {
            throw new IllegalArgumentException("Datos inválidos");
        }
        RutaDTOInfraestructura rutaInfra = crearRutaInfraestructura(
                ciudad(solicitud.getOrigen()), ciudad(solicitud.getDestino()), ruta);
        rutaInfra = subsistemaRutas.obtenerRuta(rutaInfra);
        if (rutaInfra == null) {
            LOG.warning("No se pudo obtener la ruta " + ruta + " para " + solicitud.getFolio());
            throw new IllegalStateException("Ruta no reconocida: " + ruta);
        }
        RutaDTO rutaDTO = convertirARutaDTO(rutaInfra);
        asignarRuta(solicitud, rutaDTO);
        asignarTipoUnidad(solicitud, tipoUnidad);
        if (requiereSeguroCarga) {
            asignarSeguroCarga(solicitud);
        }
        LOG.info("Propuesta generada para " + solicitud.getFolio() + ": ruta " + ruta + " (" + rutaDTO.getDistanciaKm()
                + " km), unidad " + tipoUnidad.getNombre() + (requiereSeguroCarga ? ", con seguro" : ", sin seguro"));
        return solicitud;
    }

    private RutaDTOInfraestructura crearRutaInfraestructura(String origen, String destino, String nombre) {
        return new RutaDTOInfraestructura(origen, destino, nombre, 0, null);
    }

    private RutaDTO convertirARutaDTO(RutaDTOInfraestructura rutaInfra) {
        return new RutaDTO(rutaInfra.getNombre(), rutaInfra.getOrigen(), rutaInfra.getDestino(),
                rutaInfra.getDistanciaKm(), rutaInfra.getTiempoEstimado());
    }

    // cada vez que se genera, se arma una propuesta nueva (así el seguro se puede quitar)
    private void asignarRuta(SolicitudTransporteDTO solicitud, RutaDTO ruta) {
        PropuestaOperativaDTO propuesta = new PropuestaOperativaDTO();
        propuesta.setIdPropuesta("PROP-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase());
        propuesta.setFecha(LocalDate.now());
        propuesta.setEstado(ESTADO_PROPUESTA);
        propuesta.setRutaSeleccionada(ruta);
        propuesta.setDistanciaEstimada(ruta.getDistanciaKm());
        propuesta.setTiempoEstimado(ruta.getTiempoEstimado());
        solicitud.setPropuesta(propuesta);
    }

    private void asignarTipoUnidad(SolicitudTransporteDTO solicitud, TipoUnidadDTO tipoUnidad) {
        solicitud.getPropuesta().setTipoUnidadSugerida(tipoUnidad);
    }

    private void asignarSeguroCarga(SolicitudTransporteDTO solicitud) {
        solicitud.getPropuesta().setRequiereSeguroCarga(true);
    }

    private String ciudad(PuntoTrasladoDTO punto) {
        return punto == null ? null : punto.getCiudad();
    }

    private String normalizarNombre(String nombre) {
        return nombre.replaceAll("\\s+", " ");
    }
}
