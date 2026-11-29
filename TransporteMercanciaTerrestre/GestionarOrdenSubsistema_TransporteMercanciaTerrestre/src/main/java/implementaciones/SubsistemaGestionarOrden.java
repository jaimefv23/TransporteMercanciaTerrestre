/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;


import DTOS.ClienteDTO;
import DTOS.CotizacionDTO;

import DTOS.EvaluacionTrasladoDTO;
import DTOS.MercanciaDTO;
import DTOS.OrdenTransporteDTO;
import DTOS.PropuestaOperativaDTO;
import DTOS.RutaDTO;

import DTOS.SolicitudTransporteDTO;
import DTOS.TipoUnidadDTO;
import interfaces.ISubsistemaGestionarOrden;
import java.util.List;

/**
 *
 * @author tolan
 */
public class SubsistemaGestionarOrden implements ISubsistemaGestionarOrden {

    private GestorCliente gestorCliente;
    private GestorSolicitud gestorSolicitud;
    private GestorEvaluacion gestorEvaluacion;
    private GestorPropuestaOperativa gestorPropuesta;
    private GestorCotizacion gestorCotizacion;
    private GestorOrden gestorOrden;

    public SubsistemaGestionarOrden() {
        this.gestorCliente = new GestorCliente();
        this.gestorSolicitud = new GestorSolicitud();
        this.gestorEvaluacion = new GestorEvaluacion();
        this.gestorPropuesta = new GestorPropuestaOperativa();
        this.gestorCotizacion = new GestorCotizacion();
        this.gestorOrden = new GestorOrden();
    }

    @Override
    public List<ClienteDTO> consultarClientes() {
        return gestorCliente.consultarClientes();
    }

    @Override
    public List<ClienteDTO> buscarClientes(String texto) {
        return gestorCliente.buscarClientes(texto);
    }

    @Override
    public ClienteDTO registrarCliente(ClienteDTO cliente) {
        return gestorCliente.registrarCliente(cliente);
    }

    @Override
    public boolean actualizarCliente(ClienteDTO cliente) {
        return gestorCliente.actualizarCliente(cliente);
    }

    @Override
    public List<SolicitudTransporteDTO> consultarSolicitudesPorCliente(String idCliente) {
        return gestorSolicitud.consultarSolicitudesPorCliente(idCliente);
    }

    @Override
    public SolicitudTransporteDTO generarSolicitud(ClienteDTO cliente) {
        return gestorSolicitud.iniciarSolicitud(cliente);
    }

    @Override
    public MercanciaDTO agregarMercancia(SolicitudTransporteDTO solicitud, MercanciaDTO mercancia) {
        return gestorSolicitud.agregarMercancia(solicitud, mercancia);
    }

    @Override
    public SolicitudTransporteDTO guardarSolicitud(SolicitudTransporteDTO solicitud) {
        return gestorSolicitud.guardarSolicitud(solicitud);
    }

    @Override
    public EvaluacionTrasladoDTO evaluarSolicitud(SolicitudTransporteDTO solicitud) {
        return gestorEvaluacion.evaluarSolicitud(solicitud);
    }

    @Override
    public List<TipoUnidadDTO> consultarTiposUnidad() {
        return gestorPropuesta.consultarTiposUnidad();
    }

    @Override
    public TipoUnidadDTO consultarTipoUnidadPorNombre(String nombre) {
        return gestorPropuesta.consultarTipoUnidadPorNombre(nombre);
    }

    @Override
    public SolicitudTransporteDTO generarPropuesta(SolicitudTransporteDTO solicitud, String ruta, TipoUnidadDTO tipoUnidad, boolean requiereSeguroCarga) {
        return gestorPropuesta.generarPropuesta(solicitud, ruta, tipoUnidad, requiereSeguroCarga);
    }

    @Override
    public CotizacionDTO generarCotizacion(SolicitudTransporteDTO solicitud) {
        return gestorCotizacion.generarCotizacion(solicitud);
    }

    @Override
    public OrdenTransporteDTO registrarOrden(String tipoDecision, String observaciones, SolicitudTransporteDTO solicitud, CotizacionDTO cotizacion) {
        OrdenTransporteDTO orden = gestorOrden.registrarOrden(tipoDecision, observaciones, solicitud, cotizacion);
        gestorSolicitud.marcarSolicitudGenerada(solicitud);
        return orden;
    }

   
    @Override
    public List<RutaDTO> obtenerRutas(SolicitudTransporteDTO solicitud) {
        return gestorPropuesta.obtenerRutas(solicitud);
    }
}
