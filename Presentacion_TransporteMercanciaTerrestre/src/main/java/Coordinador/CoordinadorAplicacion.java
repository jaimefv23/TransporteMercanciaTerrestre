package Coordinador;

import Control.ControlMercanciaTerrestre;
import DTOS.AsignacionOrdenDTO;
import DTOS.ClienteDTO;
import DTOS.CotizacionDTO;
import DTOS.MercanciaDTO;
import DTOS.OperadorDTO;
import DTOS.OrdenTransporteDTO;
import DTOS.PropuestaOperativaDTO;
import DTOS.RutaDTO;
import DTOS.SolicitudTransporteDTO;
import DTOS.TipoUnidadDTO;
import DTOS.UnidadDTO;
import DTOS.UsuarioDTO;
import DTOS.CambioAsignacionDTO;
import DTOS.RegistroSalidaDTO;
import Pantallas.CU03.PantallaCambioAsignacion;
import Pantallas.CU03.PantallaConfirmacionSalida;
import Pantallas.CU03.PantallaOrdenesListas;
import Pantallas.CU03.PantallaVerificacion;
import Pantallas.CU03.PantallaVerificacionActualizada;
import Pantallas.PantallaAceptacionRegistrada;
import Pantallas.PantallaAsignarOperador;
import Pantallas.PantallaAsignarVehiculo;
import Pantallas.PantallaCotizacion;
import Pantallas.PantallaDecisionCliente;
import Pantallas.PantallaDetalleCliente;
import Pantallas.PantallaEditarCliente;
import Pantallas.PantallaEditarSolicitudMercancia;
import Pantallas.PantallaEstimacionRuta;
import Pantallas.PantallaEvaluacionSolicitud;
import Pantallas.PantallaInicioSesion;
import Pantallas.PantallaMenuClientes;
import Pantallas.PantallaMotivoCancelacion;
import Pantallas.PantallaOrdenAprobadaParaFlota;
import Pantallas.PantallaOrdenGenerada;
import Pantallas.PantallaOrdenesPendientes;
import Pantallas.PantallaRegistrarCliente;
import Pantallas.PantallaRegistroSolicitudFechas;
import Pantallas.PantallaRegistroSolicitudMercancia;
import Pantallas.PantallaRevisarCotizacion;
import Pantallas.PantallaSeleccionUnidad;
import Pantallas.PantallaSolicitarModificacion;
import java.awt.Window;
import java.util.List;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 * - crea, muestra, oculta y cierra ventanas.
 * - entrega a cada vista los DTOs que necesita mostrar.
 * - no valida, no consulta el Almacen Temporal y no conoce reglas de negocio.
 *
 */

/**
 *
 * @author alex
 */
public class CoordinadorAplicacion {

    private ControlMercanciaTerrestre controlParaVistas;
    private JFrame ventanaActual;
    private JDialog dialogoActual;

    public void setControlParaVistas(ControlMercanciaTerrestre control) {
        this.controlParaVistas = control;
    }

    private void mostrar(JFrame nuevaVentana) {
        JFrame vVieja = ventanaActual;
        ventanaActual = nuevaVentana;
        nuevaVentana.setVisible(true);
        
        if (dialogoActual != null) {
            dialogoActual.dispose();
            dialogoActual = null;
        }
        
        if (vVieja != null) {
            vVieja.dispose();
        }
    }

    private void mostrarDialogo(JDialog diag) {
        dialogoActual = diag;
        diag.setVisible(true);
        dialogoActual = null; 
    }

    public void cerrarDialogo() {
        if (dialogoActual != null) {
            dialogoActual.dispose();
            dialogoActual = null;
        }
    }

    public void cerrarTodo() {
        cerrarDialogo();
        if (ventanaActual != null) {
            ventanaActual.dispose();
            ventanaActual = null;
        }
    }

    private Window getPadre() {
        if (dialogoActual != null) {
            return dialogoActual;
        } else {
            return ventanaActual;
        }
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(getPadre(), mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public void mostrarAdvertencia(String mensaje) {
        JOptionPane.showMessageDialog(getPadre(), mensaje, "Cuidado", JOptionPane.WARNING_MESSAGE);
    }

    public void mostrarConfirmacion(String mensaje) {
        JOptionPane.showMessageDialog(getPadre(), mensaje, "Aviso", JOptionPane.INFORMATION_MESSAGE);
    }

    public boolean preguntarConfirmacion(String mensaje) {
        int res = JOptionPane.showConfirmDialog(getPadre(), mensaje, "Seguro?", JOptionPane.YES_NO_OPTION);
        return res == JOptionPane.YES_OPTION;
    }

    public void mostrarInicioSesion() {
        PantallaInicioSesion p = new PantallaInicioSesion(controlParaVistas);
        mostrar(p);
    }

    public void mostrarMenuClientes(UsuarioDTO usuario, List<ClienteDTO> clientes) {
        PantallaMenuClientes p = new PantallaMenuClientes(controlParaVistas, usuario, clientes);
        mostrar(p);
    }

    public void actualizarListaClientes(List<ClienteDTO> clientes) {
        if (ventanaActual instanceof PantallaMenuClientes) {
            PantallaMenuClientes pantalla = (PantallaMenuClientes) ventanaActual;
            pantalla.mostrarClientes(clientes);
        }
    }
    
    public void mostrarRegistrarCliente() {
        mostrar(new PantallaRegistrarCliente(controlParaVistas));
    }

    public void mostrarEditarCliente(ClienteDTO cliente) {
        mostrar(new PantallaEditarCliente(controlParaVistas, cliente));
    }

    public void mostrarDetalleCliente(ClienteDTO cliente, List<SolicitudTransporteDTO> solicitudes) {
        mostrar(new PantallaDetalleCliente(controlParaVistas, cliente, solicitudes));
    }

    public void mostrarRegistroFechas(ClienteDTO cliente, SolicitudTransporteDTO solicitud) {
        mostrar(new PantallaRegistroSolicitudFechas(controlParaVistas, cliente, solicitud));
    }

    public void mostrarRegistroMercancia(SolicitudTransporteDTO solicitud) {
        mostrar(new PantallaRegistroSolicitudMercancia(controlParaVistas, solicitud));
    }

    public void mostrarEvaluacionSolicitud(SolicitudTransporteDTO solicitud) {
        mostrar(new PantallaEvaluacionSolicitud(controlParaVistas, solicitud));
    }

    public void mostrarEditarMercancia(MercanciaDTO mercancia) {
        mostrar(new PantallaEditarSolicitudMercancia(controlParaVistas, mercancia));
    }

   public void mostrarEstimacionRuta(SolicitudTransporteDTO solicitud, List<RutaDTO> rutas, String rutaSeleccionada) {
        mostrar(new PantallaEstimacionRuta(controlParaVistas, solicitud, rutas, rutaSeleccionada));
    }
   
    public void mostrarSeleccionUnidad(SolicitudTransporteDTO solicitud, List<TipoUnidadDTO> unidades,TipoUnidadDTO unidadSeleccionada, boolean requiereSeguro) {
        mostrar(new PantallaSeleccionUnidad(controlParaVistas, solicitud, unidades, unidadSeleccionada, requiereSeguro));
    }

    public void mostrarCotizacion(SolicitudTransporteDTO solicitud, PropuestaOperativaDTO propuesta, CotizacionDTO cotizacion) {
        mostrar(new PantallaCotizacion(controlParaVistas, solicitud, propuesta, cotizacion));
    }

    public void mostrarRevisarCotizacion(SolicitudTransporteDTO solicitud, PropuestaOperativaDTO propuesta, CotizacionDTO cotizacion) {
        mostrar(new PantallaRevisarCotizacion(controlParaVistas, solicitud, propuesta, cotizacion));
    }

    public void mostrarDecisionCliente(SolicitudTransporteDTO solicitud, PropuestaOperativaDTO propuesta, CotizacionDTO cotizacion) {
        mostrar(new PantallaDecisionCliente(controlParaVistas, solicitud, propuesta, cotizacion));
    }

    public void actualizarCotizacion(CotizacionDTO cotizacion) {
        if (ventanaActual instanceof PantallaDecisionCliente) {
            ((PantallaDecisionCliente) ventanaActual).actualizarDesglose(cotizacion);
        }
    }

    public void mostrarAceptacionRegistrada(SolicitudTransporteDTO solicitud, PropuestaOperativaDTO propuesta, CotizacionDTO cotizacion) {
        mostrar(new PantallaAceptacionRegistrada(controlParaVistas, solicitud, propuesta, cotizacion));
    }

    public void mostrarOrdenGenerada(SolicitudTransporteDTO solicitud, PropuestaOperativaDTO propuesta,CotizacionDTO cotizacion, OrdenTransporteDTO orden) {
        mostrar(new PantallaOrdenGenerada(controlParaVistas, solicitud, propuesta, cotizacion, orden));
    }

    public void mostrarMotivoCancelacion(boolean esRechazo) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                PantallaMotivoCancelacion d = new PantallaMotivoCancelacion(ventanaActual, controlParaVistas, esRechazo);
                mostrarDialogo(d);
            }
        });
    }

    public void mostrarSolicitarModificacion() {
        SwingUtilities.invokeLater(() -> {
            PantallaSolicitarModificacion d = new PantallaSolicitarModificacion(ventanaActual, controlParaVistas);
            mostrarDialogo(d);
        });
    }
    
    // CU-02 Asignar Ordenes
    public void mostrarOrdenesPendientes(List<OrdenTransporteDTO> ordenes) {
        mostrar(new PantallaOrdenesPendientes(controlParaVistas, ordenes));
    }

    public void mostrarAsignarVehiculo(OrdenTransporteDTO orden, List<UnidadDTO> unidades) {
        mostrar(new PantallaAsignarVehiculo(controlParaVistas, orden, unidades));
    }

    public void mostrarAsignarOperador(AsignacionOrdenDTO asignacion, List<OperadorDTO> operadores) {
        mostrar(new PantallaAsignarOperador(controlParaVistas, asignacion, operadores));
    }

    public void mostrarOrdenAprobadaParaFlota(AsignacionOrdenDTO asignacion) {
        mostrar(new PantallaOrdenAprobadaParaFlota(controlParaVistas, asignacion));
    }
    
    // CU-03 Registrar Salida
    public void mostrarOrdenesListas(List<OrdenTransporteDTO> ordenes) {
        mostrar(new PantallaOrdenesListas(controlParaVistas, ordenes));
    }

    public void mostrarVerificacion(AsignacionOrdenDTO asignacion, List<CambioAsignacionDTO> historial) {
        mostrar(new PantallaVerificacion(controlParaVistas, asignacion, historial));
    }

    public void mostrarCambioAsignacion(AsignacionOrdenDTO asignacion, List<OperadorDTO> operadores, List<UnidadDTO> unidades) {
        mostrar(new PantallaCambioAsignacion(controlParaVistas, asignacion, operadores, unidades));
    }

    public void mostrarVerificacionActualizada(AsignacionOrdenDTO asignacion, List<CambioAsignacionDTO> historial) {
        mostrar(new PantallaVerificacionActualizada(controlParaVistas, asignacion, historial));
    }

    public void mostrarConfirmacionSalida(RegistroSalidaDTO registro) {
        mostrar(new PantallaConfirmacionSalida(controlParaVistas, registro));
    }
}
