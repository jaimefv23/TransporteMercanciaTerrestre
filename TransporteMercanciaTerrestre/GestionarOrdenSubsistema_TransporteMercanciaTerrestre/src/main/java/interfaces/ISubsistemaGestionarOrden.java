/*
 * Click nbfs//nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs//nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaces;

import DTOS.ClienteDTO;
import DTOS.CotizacionDTO;
import DTOS.EvaluacionTrasladoDTO;
import DTOS.MercanciaDTO;
import DTOS.OrdenTransporteDTO;
import DTOS.RutaDTO;
import DTOS.SolicitudTransporteDTO;
import DTOS.TipoUnidadDTO;
import java.util.List;

/**
 *
 * @author tolan
 */
public interface ISubsistemaGestionarOrden {
    
    // Clientes
    public abstract List<ClienteDTO> consultarClientes();
    public abstract List<ClienteDTO> buscarClientes(String texto);
    public abstract ClienteDTO registrarCliente(ClienteDTO cliente);
    public abstract boolean actualizarCliente(ClienteDTO cliente);

    // Solicitud
    public abstract List<SolicitudTransporteDTO> consultarSolicitudesPorCliente(String idCliente);
    public abstract SolicitudTransporteDTO generarSolicitud(ClienteDTO cliente);
    public abstract MercanciaDTO agregarMercancia(SolicitudTransporteDTO solicitud, MercanciaDTO mercancia);
    public abstract SolicitudTransporteDTO guardarSolicitud(SolicitudTransporteDTO solicitud);

    // Evaluación
    public abstract EvaluacionTrasladoDTO evaluarSolicitud(SolicitudTransporteDTO solicitud);

    // Propuesta operativa
    public abstract List<TipoUnidadDTO> consultarTiposUnidad();
    public abstract TipoUnidadDTO consultarTipoUnidadPorNombre(String nombre);
    public abstract SolicitudTransporteDTO generarPropuesta(SolicitudTransporteDTO solicitud, String ruta, TipoUnidadDTO tipoUnidad, boolean requiereSeguroCarga);

    // Cotización
    public abstract CotizacionDTO generarCotizacion(SolicitudTransporteDTO solicitud);

    // Oeden
    public abstract OrdenTransporteDTO registrarOrden(String tipoDecision, String observaciones, SolicitudTransporteDTO solicitud, CotizacionDTO cotizacion);
   
    // Rutas
    public abstract List<RutaDTO> obtenerRutas(SolicitudTransporteDTO solicitud);

}
