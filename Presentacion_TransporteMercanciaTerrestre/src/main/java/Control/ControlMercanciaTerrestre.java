package Control;

import Coordinador.CoordinadorAplicacion;
import Validaciones.ValidadorPresentacion;
import DTOS.*;
import Implementaciones.SubsistemaGestionAsignacion;
import Interfaces.ISubsistemaGestionAsignacion;

import implementaciones.SubsistemaGestionSalida;
import interfaces.ISubsistemaGestionSalida;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import interfaces.ISubsistemaGestionarOrden;
import interfaces.ISubsistemaInicioSesion;
import implementaciones.SubsistemaGestionarOrden;
import implementaciones.SubsistemaInicioSesion;
import java.util.List;

/**
 *
 * @author Jaime
 */
public class ControlMercanciaTerrestre {

    private final CoordinadorAplicacion coordinador;
    private final ValidadorPresentacion validador = new ValidadorPresentacion();

    private final ISubsistemaGestionarOrden gestionarOrden = new SubsistemaGestionarOrden();
    private final ISubsistemaInicioSesion inicioSesion = new SubsistemaInicioSesion();

    // CU-02 
    private final ISubsistemaGestionAsignacion gestionAsignacion = new SubsistemaGestionAsignacion();
    
    // CU-03 
    private final ISubsistemaGestionSalida gestionSalida = new SubsistemaGestionSalida();
    
    private UsuarioDTO usuarioActual;
    private ClienteDTO clienteSeleccionado;
    private SolicitudTransporteDTO solicitudActual;
    private EvaluacionTrasladoDTO evaluacionActual;
    private String rutaSeleccionada = "A";
    private TipoUnidadDTO unidadSeleccionada;
    private boolean requiereSeguroCarga = false;
    private PropuestaOperativaDTO propuestaActual;
    private CotizacionDTO cotizacionActual;
    private OrdenTransporteDTO ordenActual;
    
    private String tipoDecision;
    private String observacionesDecision;
    
    // CU-02 
    private OrdenTransporteDTO ordenPorAsignar;
    private AsignacionOrdenDTO asignacionActual;
    
    // CU-03
    private AsignacionOrdenDTO asignacionEnVerificacion;

    public ControlMercanciaTerrestre(CoordinadorAplicacion coordinador) {
        this.coordinador = coordinador;
    }

    // inicio de sesion
    public void iniciarSesion(String nombre, String contrasenia) {
        if (validador.esTextoVacio(nombre)) {
            coordinador.mostrarError("Ingrese su usuario.");
            return;
        }
        if (validador.esTextoVacio(contrasenia)) {
            coordinador.mostrarError("Ingrese su contraseña.");
            return;
        }

        UsuarioDTO usuario = inicioSesion.autenticarUsuario(nombre.trim(), contrasenia);

        if (usuario == null) {
            coordinador.mostrarError("Usuario o contraseña incorrectos.");
            return;
        }
        this.usuarioActual = usuario;
        irAMenuClientes();
    }

    // clientes
    public void irAMenuClientes() {
        limpiarFlujoSolicitud();
        coordinador.mostrarMenuClientes(usuarioActual, gestionarOrden.consultarClientes());
    }

    public void buscarClientes(String texto) {
        coordinador.actualizarListaClientes(gestionarOrden.buscarClientes(texto));
    }

    public void limpiarFiltrosClientes() {
        coordinador.actualizarListaClientes(gestionarOrden.consultarClientes());
    }

    public void irARegistrarCliente() {
        coordinador.mostrarRegistrarCliente();
    }

    public void irAEditarCliente(ClienteDTO cliente) {
        this.clienteSeleccionado = cliente;
        coordinador.mostrarEditarCliente(cliente);
    }

    public void irADetalleCliente(ClienteDTO cliente) {
        this.clienteSeleccionado = cliente;
        limpiarFlujoSolicitud();
        coordinador.mostrarDetalleCliente(cliente, gestionarOrden.consultarSolicitudesPorCliente(cliente.getIdCliente()));
    }

    public void registrarCliente(String nombre, String telefono, String correo, String rfc) {
        String error = validarDatosCliente(nombre, telefono, correo, rfc, true);
        if (error != null) {
            coordinador.mostrarError(error);
            return;
        }
        ClienteDTO nuevo = new ClienteDTO(null, nombre.trim(), correo.trim(), rfc.trim().toUpperCase(), telefono.trim());
        try {
            gestionarOrden.registrarCliente(nuevo);
        } catch (RuntimeException e) {
            coordinador.mostrarError(e.getMessage());
            return;
        }
        irAMenuClientes();
        coordinador.mostrarConfirmacion("Cliente registrado correctamente.");
    }

    public void guardarCambiosCliente(ClienteDTO cliente, String nombre, String correo, String telefono) {
        String error = validarDatosCliente(nombre, telefono, correo, null, false);
        if (error != null) {
            coordinador.mostrarError(error);
            return;
        }
        cliente.setNombre(nombre.trim());
        cliente.setCorreo(correo.trim());
        cliente.setTelefono(telefono.trim());
        try {
            gestionarOrden.actualizarCliente(cliente);
        } catch (RuntimeException e) {
            coordinador.mostrarError(e.getMessage());
            return;
        }
        irAMenuClientes();
        coordinador.mostrarConfirmacion("Cliente actualizado correctamente.");
    }

    private String validarDatosCliente(String nombre, String telefono, String correo, String rfc, boolean validarRfc) {

        if (validador.esTextoVacio(nombre)) {
            return "El nombre es obligatorio.";
        }
        if (!validador.esNombreValido(nombre)) {
            return "El nombre solo puede contener letras y espacios.";
        }
        if (validador.esTextoVacio(telefono)) {
            return "El teléfono es obligatorio.";
        }
        if (!validador.esTelefonoValido(telefono)) {
            return "El teléfono debe tener 10 dígitos numéricos.";
        }
        if (validador.esTextoVacio(correo)) {
            return "El correo es obligatorio.";
        }
        if (!validador.esCorreoValido(correo)) {
            return "El correo no tiene un formato válido (ejemplo: nombre@dominio.com).";
        }
        if (validarRfc) {
            if (validador.esTextoVacio(rfc)) {
                return "El RFC es obligatorio.";
            }
            if (!validador.esRfcValido(rfc)) {
                return "El RFC no tiene un formato válido (12 o 13 caracteres, ejemplo: XGUA030211VM5).";
            }
        }
        return null;
    }

    // solicitud
    public void iniciarSolicitud() {

        limpiarFlujoSolicitud();
        this.solicitudActual = gestionarOrden.generarSolicitud(clienteSeleccionado);
        coordinador.mostrarRegistroFechas(clienteSeleccionado, solicitudActual);
    }

    public void irARegistroFechas() {
        coordinador.mostrarRegistroFechas(clienteSeleccionado, solicitudActual);
    }

    public void guardarOrigenDestino(PuntoTrasladoDTO origen, PuntoTrasladoDTO destino, Date fechaCarga, Date fechaEntrega, String notas) {
        String error = validarPunto(origen, "Origen");
        if (error == null) {
            error = validarPunto(destino, "Destino");
        }
        if (error == null && !validador.esFechaValida(fechaCarga)) {
            error = "Seleccione la fecha de carga.";
        }
        if (error == null && !validador.esFechaValida(fechaEntrega)) {
            error = "Seleccione la fecha de entrega.";
        }
        LocalDate carga = null;
        LocalDate entrega = null;
        if (error == null) {
            carga = aLocalDate(fechaCarga);
            entrega = aLocalDate(fechaEntrega);
            if (!validador.esFechaNoPasada(carga)) {
                error = "La fecha de carga no puede ser anterior a hoy.";
            } else if (entrega.isBefore(carga)) {
                error = "La fecha de entrega no puede ser anterior a la fecha de carga.";
            }
        }
        if (error != null) {
            coordinador.mostrarError(error);
            return;
        }
        solicitudActual.setOrigen(origen);
        solicitudActual.setDestino(destino);
        solicitudActual.setFechaCarga(carga);
        solicitudActual.setFechaEntrega(entrega);
        solicitudActual.setObservaciones(notas == null ? "" : notas.trim());
        coordinador.mostrarRegistroMercancia(solicitudActual);
    }

    private String validarPunto(PuntoTrasladoDTO p, String etiqueta) {
        if (validador.esTextoVacio(p.getCalle())) {
            return etiqueta + ": la calle es obligatoria.";
        }
        if (validador.esTextoVacio(p.getNumero())) {
            return etiqueta + ": el número es obligatorio.";
        }
        if (validador.esTextoVacio(p.getColonia())) {
            return etiqueta + ": la colonia es obligatoria.";
        }
        if (validador.esTextoVacio(p.getCodigoPostal())) {
            return etiqueta + ": el código postal es obligatorio.";
        }
        if (!validador.esCodigoPostalValido(p.getCodigoPostal())) {
            return etiqueta + ": el código postal debe tener 5 dígitos.";
        }
        if (validador.esTextoVacio(p.getCiudad())) {
            return etiqueta + ": la ciudad es obligatoria.";
        }
        if (validador.esTextoVacio(p.getEstado())) {
            return etiqueta + ": el estado es obligatorio.";
        }
        if (validador.esTextoVacio(p.getNomContacto())) {
            return etiqueta + ": el nombre de contacto es obligatorio.";
        }

        if (!validador.esNombreValido(p.getNomContacto())) {
            return etiqueta + ": el nombre de contacto solo puede contener letras y espacios.";
        }
        if (validador.esTextoVacio(p.getTelContacto())) {
            return etiqueta + ": el teléfono de contacto es obligatorio.";
        }
        if (!validador.esTelefonoValido(p.getTelContacto())) {
            return etiqueta + ": el teléfono de contacto debe tener 10 dígitos numéricos.";
        }
        if (validador.esTextoVacio(p.getVentanaHoraria())) {
            return etiqueta + ": la ventana horaria es obligatoria (ejemplo: 08:00 - 12:00).";
        }
        return null;
    }

    private LocalDate aLocalDate(Date fecha) {
        return fecha.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    // cancelacion
    public void solicitarCancelacion() {
        coordinador.mostrarMotivoCancelacion(false);
    }

    public void solicitarRechazo() {
        coordinador.mostrarMotivoCancelacion(true);
    }

    public void cerrarDialogo() {
        coordinador.cerrarDialogo();
    }

    public void confirmarCancelacion(String motivo, boolean esRechazo) {
        if (validador.esTextoVacio(motivo)) {
            coordinador.mostrarError("Indique el motivo.");
            return;
        }
        if (esRechazo) {
            solicitudActual.setEstado("RECHAZADA");
            solicitudActual.setMotivoEstado(motivo.trim());
            registrarDecision("RECHAZAR", motivo.trim());
            gestionarOrden.guardarSolicitud(solicitudActual);
        }
        irAMenuClientes();
        coordinador.mostrarConfirmacion(esRechazo ? "La propuesta fue rechazada y el motivo quedó registrado." : "La solicitud fue cancelada.");
    }

    // captura de mercancía
    public MercanciaDTO agregarMercancia(String nombre, String cantidad, String empaque, String peso, String largo, String ancho, String alto, String condiciones, String observaciones) {
        String error = null;
        if (validador.esTextoVacio(nombre)) {
            error = "El concepto de la mercancía es obligatorio.";
        } else if (!validador.esNumeroEntero(cantidad) || Integer.parseInt(cantidad.trim()) <= 0) {
            error = "La cantidad debe ser un número entero mayor a cero.";
        } else if (!validador.esSeleccionValida(empaque)) {
            error = "Seleccione el tipo de empaque.";
        } else if (!esDecimalPositivo(peso)) {
            error = "El peso debe ser un número mayor a cero.";
        } else if (!esDecimalPositivo(largo)) {
            error = "El largo debe ser un número mayor a cero.";
        } else if (!esDecimalPositivo(ancho)) {
            error = "El ancho debe ser un número mayor a cero.";
        } else if (!esDecimalPositivo(alto)) {
            error = "El alto debe ser un número mayor a cero.";
        }
        if (error != null) {
            coordinador.mostrarError(error);
            return null;
        }

        MercanciaDTO m = new MercanciaDTO();
        m.setNombre(nombre.trim());
        m.setCantidad(Integer.parseInt(cantidad.trim()));
        m.setTipoEmpaque(empaque.trim());
        m.setPeso(Double.parseDouble(peso.trim()));
        m.setLargo(Double.parseDouble(largo.trim()));
        m.setAncho(Double.parseDouble(ancho.trim()));
        m.setAlto(Double.parseDouble(alto.trim()));
        m.setCondicionesEsp(condiciones == null ? null : condiciones.trim());
        m.setInfoAdicional(observaciones == null ? null : observaciones.trim());

        try {
            return gestionarOrden.agregarMercancia(solicitudActual, m);
        } catch (RuntimeException e) {
            coordinador.mostrarError(e.getMessage());
            return null;
        }
    }

    private boolean esDecimalPositivo(String texto) {
        return validador.esDecimalPositivo(texto);
    }

    public void regresarACaptura() {
        coordinador.mostrarRegistroMercancia(solicitudActual);
    }

    public void finalizarCapturaMercancia() {
        if (solicitudActual.getMercancias().isEmpty()) {
            coordinador.mostrarAdvertencia("Agregue al menos una mercancía antes de continuar.");
            return;
        }
        coordinador.mostrarEvaluacionSolicitud(solicitudActual);
    }

    // evaluacion
    public void irAEvaluacion() {
        coordinador.mostrarEvaluacionSolicitud(solicitudActual);
    }

    public void editarMercancia(int indice) {
        if (!validador.esIndiceSeleccionado(indice) || indice >= solicitudActual.getMercancias().size()) {
            coordinador.mostrarAdvertencia("Seleccione una mercancía de la tabla para editarla.");
            return;
        }
        coordinador.mostrarEditarMercancia(solicitudActual.getMercancias().get(indice));
    }

    public void guardarEdicionMercancia(MercanciaDTO mercancia, String peso, String dimensiones,
            String empaque, String observaciones, String condiciones) {
        if (!esDecimalPositivo(peso)) {
            coordinador.mostrarError("El peso individual debe ser un número mayor a cero.");
            return;
        }
        String[] partes = dimensiones == null ? new String[0] : dimensiones.trim().split("\\s*[×xX]\\s*");
        if (partes.length != 3 || !esDecimalPositivo(partes[0]) || !esDecimalPositivo(partes[1]) || !esDecimalPositivo(partes[2])) {
            coordinador.mostrarError("Las dimensiones deben tener el formato Largo × Ancho × Alto (en metros), " + "con números mayores a cero. Ejemplo: 1×0.5×1");
            return;
        }
        if (!validador.esSeleccionValida(empaque)) {
            coordinador.mostrarError("Seleccione el tipo de empaque.");
            return;
        }
        mercancia.setPeso(Double.parseDouble(peso.trim()));
        mercancia.setLargo(Double.parseDouble(partes[0].trim()));
        mercancia.setAncho(Double.parseDouble(partes[1].trim()));
        mercancia.setAlto(Double.parseDouble(partes[2].trim()));
        mercancia.setTipoEmpaque(empaque.trim());
        mercancia.setInfoAdicional(validador.esTextoVacio(observaciones) ? "N/A" : observaciones.trim());
        mercancia.setCondicionesEsp(validador.esTextoVacio(condiciones) ? "Ninguna" : condiciones.trim());
        coordinador.mostrarEvaluacionSolicitud(solicitudActual);
    }

    public void finalizarEvaluacion() {
        if (solicitudActual.getMercancias().isEmpty()) {
            coordinador.mostrarAdvertencia("La solicitud no tiene mercancías registradas.");
            return;
        }
        this.evaluacionActual = gestionarOrden.evaluarSolicitud(solicitudActual);
        if ("NO_VIABLE".equals(evaluacionActual.getEstado())) {
            coordinador.mostrarAdvertencia("La solicitud no es viable: " + evaluacionActual.getObservaciones());
            return;
        }
        irAEstimacionRuta();
    }

    // ruta, unidad y cotizacion
    public void irAEstimacionRuta() {
        List<RutaDTO> rutas;
        try {
            rutas = gestionarOrden.obtenerRutas(solicitudActual);
        } catch (RuntimeException e) {
            coordinador.mostrarError("No se pudieron calcular las rutas: " + e.getMessage());
            return;
        }
        if (rutas.size() < 2) {
            rutaSeleccionada = "A";
        }
        coordinador.mostrarEstimacionRuta(solicitudActual, rutas, rutaSeleccionada);
    }

    public void seleccionarRuta(String ruta) {
        this.rutaSeleccionada = ruta;
    }

    public void confirmarRuta(String ruta) {
        if (!validador.esSeleccionValida(ruta)) {
            coordinador.mostrarAdvertencia("Seleccione una ruta para continuar.");
            return;
        }
        this.rutaSeleccionada = ruta;
        irASeleccionUnidad();
    }

    public void irASeleccionUnidad() {
        coordinador.mostrarSeleccionUnidad(solicitudActual, gestionarOrden.consultarTiposUnidad(),
                unidadSeleccionada, requiereSeguroCarga);
    }

    public void confirmarUnidad(String nombreUnidad, boolean seguro) {
        if (!validador.esSeleccionValida(nombreUnidad)) {
            coordinador.mostrarAdvertencia("Seleccione un tipo de unidad para continuar.");
            return;
        }
        TipoUnidadDTO tipo = gestionarOrden.consultarTipoUnidadPorNombre(nombreUnidad);
        if (tipo == null) {
            coordinador.mostrarError("El tipo de unidad seleccionado no existe en el catálogo.");
            return;
        }
        this.unidadSeleccionada = tipo;
        this.requiereSeguroCarga = seguro;
        
        if (!solicitarPropuestaYCotizacion()) {
            return;
        }
        coordinador.mostrarCotizacion(solicitudActual, propuestaActual, cotizacionActual);
    }

    private boolean solicitarPropuestaYCotizacion() {
        try {
            solicitudActual = gestionarOrden.generarPropuesta(solicitudActual, rutaSeleccionada, unidadSeleccionada, requiereSeguroCarga);
            propuestaActual = solicitudActual.getPropuesta();
            cotizacionActual = gestionarOrden.generarCotizacion(solicitudActual);
            return true;
        } catch (RuntimeException e) {
            coordinador.mostrarError(e.getMessage());
            return false;
        }
    }

    public void irACotizacion() {
        coordinador.mostrarCotizacion(solicitudActual, propuestaActual, cotizacionActual);
    }

    public void irARevisarCotizacion() {
        coordinador.mostrarRevisarCotizacion(solicitudActual, propuestaActual, cotizacionActual);
    }

    public void irADecisionCliente() {
        coordinador.mostrarDecisionCliente(solicitudActual, propuestaActual, cotizacionActual);
    }

    public void cambiarSeguroCarga(boolean seguro) {
        this.requiereSeguroCarga = seguro;
        if (solicitarPropuestaYCotizacion()) {
            coordinador.actualizarCotizacion(cotizacionActual);
        }
    }

    // decision
    public void registrarDecisionCliente(String tipo, String notas) {
        if (!validador.esSeleccionValida(tipo)) {
            coordinador.mostrarAdvertencia("Seleccione la decisión del cliente (aceptar, modificar o rechazar).");
            return;
        }
        switch (tipo) {
            case "ACEPTACION":
                registrarDecision("ACEPTACION", validador.esTextoVacio(notas) ? "Aceptación total de la propuesta" : notas.trim());
                coordinador.mostrarAceptacionRegistrada(solicitudActual, propuestaActual, cotizacionActual);
                break;
            case "MODIFICACIONES":
                coordinador.mostrarSolicitarModificacion();
                break;
            case "RECHAZAR":
                solicitarRechazo();
                break;
            default:
                coordinador.mostrarError("Decisión no reconocida.");
        }
    }

    public void confirmarSolicitudModificacion(boolean cambioMercancia, boolean cambioRuta) {
        if (!cambioMercancia && !cambioRuta) {
            coordinador.mostrarAdvertencia("Seleccione qué desea modificar.");
            return;
        }
        registrarDecision("MODIFICACIONES", cambioMercancia ? "Cambio de mercancía" : "Cambio de ruta");
        if (cambioMercancia) {
            coordinador.mostrarEvaluacionSolicitud(solicitudActual);
        } else {
            irAEstimacionRuta();
        }
    }

    private void registrarDecision(String tipo, String observaciones) {
        this.tipoDecision = tipo;
        this.observacionesDecision = observaciones;
    }

    // orden
    public void irAAceptacionRegistrada() {
        coordinador.mostrarAceptacionRegistrada(solicitudActual, propuestaActual, cotizacionActual);
    }

    public void generarOrden() {

        if (solicitudActual == null || cotizacionActual == null || propuestaActual == null || unidadSeleccionada == null) {
            coordinador.mostrarAdvertencia("Faltan datos de la solicitud para generar la orden.");
            return;
        }

        try {
            this.ordenActual = gestionarOrden.registrarOrden(tipoDecision, observacionesDecision, solicitudActual, cotizacionActual);
        } catch (RuntimeException e) {
            coordinador.mostrarError(e.getMessage());
            return;
        }

        coordinador.mostrarOrdenGenerada(solicitudActual, propuestaActual, cotizacionActual, ordenActual);
    }

    public void enviarOrdenPorCorreo() {

        if (ordenActual == null) {
            coordinador.mostrarAdvertencia("No hay una orden generada para enviar.");
            return;
        }

        ClienteDTO cliente = solicitudActual != null ? solicitudActual.getCliente() : null;
        String correo = cliente != null ? cliente.getCorreo() : null;
        if (validador.esTextoVacio(correo) || !validador.esCorreoValido(correo)) {
            coordinador.mostrarError("El cliente no tiene un correo válido registrado.");
            return;
        }
        coordinador.mostrarConfirmacion("La orden " + ordenActual.getFolio() + " fue enviada a " + correo + ".");
    }

    public void finalizarProceso() {
        irAMenuClientes();
        coordinador.mostrarConfirmacion("El proceso finalizó. La orden quedó registrada.");
    }

    private void limpiarFlujoSolicitud() {
        this.solicitudActual = null;
        this.evaluacionActual = null;
        this.rutaSeleccionada = "A";
        this.unidadSeleccionada = null;
        this.requiereSeguroCarga = false;
        this.propuestaActual = null;
        this.cotizacionActual = null;
        this.ordenActual = null;
        this.tipoDecision = null;
        this.observacionesDecision = null;
    }

    public ValidadorPresentacion getValidador() {
        return validador;
    }

    // CU-02 (ASIGNAR ORDENES) !!!!!!!!!
    public void irAOrdenesPendientes() {
        ordenPorAsignar = null;
        asignacionActual = null;
        coordinador.mostrarOrdenesPendientes(gestionAsignacion.consultarOrdenesPendientes());
    }

    public void seleccionarOrdenPendiente(OrdenTransporteDTO orden) {
        try {
            List<UnidadDTO> unidades = gestionAsignacion.consultarUnidades(orden);
            if (!hayUnidadDisponible(unidades)) {
                coordinador.mostrarAdvertencia("No hay ni una unidad disponible actualmente, intente después.");
                return;
            }
            ordenPorAsignar = orden;
            asignacionActual = null;
            coordinador.mostrarAsignarVehiculo(orden, unidades);
        } catch (IllegalArgumentException e) {
            coordinador.mostrarError(e.getMessage());
        }
    }

    public void irAAsignarOperador(UnidadDTO unidad) {
        if (unidad == null) {
            coordinador.mostrarAdvertencia("Seleccione un vehículo para continuar.");
            return;
        }
        try {
            AsignacionOrdenDTO asignacion = gestionAsignacion.asignarUnidad(ordenPorAsignar, unidad);
            List<OperadorDTO> operadores = gestionAsignacion.consultarOperadores(ordenPorAsignar);
            if (!hayOperadorDisponible(operadores)) {
                coordinador.mostrarAdvertencia("No hay ni un operador disponible actualmente, intente después.");
                irAOrdenesPendientes();
                return;
            }
            asignacionActual = asignacion;
            coordinador.mostrarAsignarOperador(asignacionActual, operadores);
        } catch (IllegalArgumentException e) {
            coordinador.mostrarError(e.getMessage());
        }
    }

    public void finalizarAsignacion(OperadorDTO operador) {
        if (operador == null) {
            coordinador.mostrarAdvertencia("Seleccione un operador para continuar.");
            return;
        }
        try {
            asignacionActual = gestionAsignacion.asignarOperador(asignacionActual, operador);
            OrdenTransporteDTO ordenAsignada = gestionAsignacion.finalizarAsignacion(asignacionActual);
            asignacionActual.setOrden(ordenAsignada);
            coordinador.mostrarOrdenAprobadaParaFlota(asignacionActual);
            ordenPorAsignar = null;
        } catch (IllegalArgumentException e) {
            coordinador.mostrarError(e.getMessage());
        }
    }

    public void regresarAOrdenesPendientes() {
        irAOrdenesPendientes();
    }

    public void regresarAAsignarVehiculo() {
        seleccionarOrdenPendiente(ordenPorAsignar);
    }

    private boolean hayUnidadDisponible(List<UnidadDTO> unidades) {
        for (UnidadDTO u : unidades) {
            if ("DISPONIBLE".equals(u.getDisponibilidad())) {
                return true;
            }
        }
        return false;
    }

    private boolean hayOperadorDisponible(List<OperadorDTO> operadores) {
        for (OperadorDTO o : operadores) {
            if ("DISPONIBLE".equals(o.getDisponibilidad())) {
                return true;
            }
        }
        return false;
    }
    
    // CU-03 (REGISTRAR SALIDA)
    public void irAOrdenesListas() {
        asignacionEnVerificacion = null;
        coordinador.mostrarOrdenesListas(gestionSalida.consultarOrdenesListas());
    }

    public void seleccionarOrdenLista(String folio) {
        AsignacionOrdenDTO asignacion = gestionSalida.consultarAsignacion(folio);
        if (asignacion == null) {
            coordinador.mostrarAdvertencia("La orden " + folio + " no tiene unidad y operador asignados.");
            return;
        }
        asignacionEnVerificacion = asignacion;
        coordinador.mostrarVerificacion(asignacion, gestionSalida.consultarHistorialCambios(folio));
    }

    public void irACambioAsignacion() {
        try {
            OrdenTransporteDTO orden = asignacionEnVerificacion.getOrden();
            List<OperadorDTO> operadores = gestionSalida.consultarOperadoresDisponibles(orden);
            List<UnidadDTO> unidades = gestionSalida.consultarUnidadesDisponibles(orden);
            coordinador.mostrarCambioAsignacion(asignacionEnVerificacion, operadores, unidades);
        } catch (IllegalArgumentException e) {
            coordinador.mostrarError(e.getMessage());
        }
    }

    public void confirmarCambioAsignacion(OperadorDTO nuevoOperador, UnidadDTO nuevaUnidad, String motivo, String observaciones) {
        String folio = asignacionEnVerificacion.getOrden().getFolio();
        CambioAsignacionDTO datosCambio = new CambioAsignacionDTO();
        datosCambio.setFolioOrden(folio);
        datosCambio.setMotivo(motivo);
        datosCambio.setObservaciones(observaciones);
        datosCambio.setRealizadoPor(getNombreUsuario());
        try {
            asignacionEnVerificacion = gestionSalida.cambiarAsignacion(asignacionEnVerificacion, nuevoOperador, nuevaUnidad, datosCambio);
            coordinador.mostrarVerificacionActualizada(asignacionEnVerificacion, gestionSalida.consultarHistorialCambios(folio));
        } catch (IllegalArgumentException e) {
            coordinador.mostrarAdvertencia(e.getMessage());
        }
    }

    public void registrarSalida(RegistroSalidaDTO registro) {
        registro.setAsignacion(asignacionEnVerificacion);
        registro.setRegistradoPor(getNombreUsuario());
        try {
            RegistroSalidaDTO registrado = gestionSalida.registrarSalida(registro);
            asignacionEnVerificacion = null;
            coordinador.mostrarConfirmacionSalida(registrado);
        } catch (IllegalArgumentException e) {
            coordinador.mostrarAdvertencia(e.getMessage());
        }
    }

    public void regresarAVerificacion() {
        String folio = asignacionEnVerificacion.getOrden().getFolio();
        coordinador.mostrarVerificacion(asignacionEnVerificacion, gestionSalida.consultarHistorialCambios(folio));
    }

    public void regresarAOrdenesListas() {
        irAOrdenesListas();
    }

    public String getNombreUsuario() {
        return usuarioActual != null ? usuarioActual.getNombre() : "-";
    }
    
}
