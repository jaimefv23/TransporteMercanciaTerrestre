package Almacen;
import Entidades.AsignacionOrden;
import Entidades.Cliente;
import Entidades.Mercancia;
import Entidades.Operador;
import Entidades.OrdenTransporte;
import Entidades.PuntoTraslado;
import Entidades.SolicitudTransporte;
import Entidades.TipoUnidad;
import Entidades.Unidad;
import Entidades.Usuario;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


/**
 *
 * @author alex
 */
public class AlmacenTemporal {

    private static AlmacenTemporal instancia;

    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Cliente> clientes = new ArrayList<>();
    private final List<SolicitudTransporte> solicitudes = new ArrayList<>();
    private final List<OrdenTransporte> ordenes = new ArrayList<>();
    private final List<TipoUnidad> tiposUnidad = new ArrayList<>();

    // CU-02
    private final List<Unidad> unidades = new ArrayList<>();
    private final List<Operador> operadores = new ArrayList<>();
    private final List<AsignacionOrden> asignaciones = new ArrayList<>();
    private int contadorAsignaciones = 0;
    
    private AlmacenTemporal() {
        cargarDatosDePrueba();
    }

    public static synchronized AlmacenTemporal getInstancia() {
        if (instancia == null) {
            instancia = new AlmacenTemporal();
        }
        return instancia;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public List<SolicitudTransporte> getSolicitudes() {
        return solicitudes;
    }

    public List<OrdenTransporte> getOrdenes() {
        return ordenes;
    }

    public List<TipoUnidad> getTiposUnidad() {
        return tiposUnidad;
    }

    public List<Unidad> getUnidades() {
        return unidades;
    }

    public List<Operador> getOperadores() {
        return operadores;
    }

    public List<AsignacionOrden> getAsignaciones() {
        return asignaciones;
    }
    
    // el almacén le da el id a la asignación al guardarla (como un AUTO_INCREMENT)
    public synchronized AsignacionOrden agregarAsignacion(AsignacionOrden asignacion) {
        contadorAsignaciones++;
        asignacion.setIdAsignacion(String.format("ASG-%04d", contadorAsignaciones));
        asignaciones.add(asignacion);
        return asignacion;
    }

    private void cargarDatosDePrueba() {
        usuarios.add(new Usuario("USR-001", "Coordinador", "1234"));

        Cliente alejandro = new Cliente("CLI-0001", "Alejandro", "alexibarra123@gmail.com", "XGUA030211VM5", "6442583713");
        clientes.add(alejandro);
        clientes.add(new Cliente("CLI-0002", "Pablo", "pablo@gmail.com", "RKIN120601WN1", "6555555555"));
        clientes.add(new Cliente("CLI-0003", "Diego", "diego@gmail.com", "YGKK710620ZI3", "6555555555"));
        clientes.add(new Cliente("CLI-0004", "Maria", "maria@gmail.com", "CRXK860601OS5", "6555555555"));

        tiposUnidad.add(new TipoUnidad("TU-01", "Camión Refrigerado", 20000, 40, "Refrigerada", "Control de temperatura"));
        tiposUnidad.add(new TipoUnidad("TU-02", "Torton con Cortina", 15000, 35, "Cortina", "Ninguna"));
        tiposUnidad.add(new TipoUnidad("TU-03", "Trailer Caja Seca", 30000, 80, "Seca", "Ninguna"));
        tiposUnidad.add(new TipoUnidad("TU-04", "Camión Plataforma", 25000, 60, "Plataforma", "Maniobras especiales"));
        tiposUnidad.add(new TipoUnidad("TU-05", "Camioneta 3.5 Ton", 3500, 12, "Seca", "Ninguna"));
        tiposUnidad.add(new TipoUnidad("TU-06", "Trailer Refrigerado", 30000, 80, "Refrigerada", "Control de temperatura"));

        SolicitudTransporte previa = new SolicitudTransporte();
        previa.setFolio("SOL-0001");
        previa.setFechaRegistro(LocalDate.now().minusDays(11));
        previa.setCliente(alejandro);
        previa.setFechaCarga(LocalDate.now().minusDays(10));
        previa.setFechaEntrega(LocalDate.now().minusDays(9));
        previa.setEstado("CREADA");
        previa.setOrigen(new PuntoTraslado("PT-1", "Av. Sonora", "100", "Centro", "85000", "Cd. Obregón", "Sonora",
                "", "Alejandro", "6442583713", "08:00 - 12:00"));
        previa.setDestino(new PuntoTraslado("PT-2", "Blvd. Kino", "250", "Pitic", "83150", "Hermosillo", "Sonora",
                "", "Pablo", "6555555555", "09:00 - 14:00"));
        previa.getMercancias().add(new Mercancia("MER-0001", "Pasteles", 20, "Cajas", 1.5, 0.4, 0.4, 0.3, "N/A", "Frágil"));
        solicitudes.add(previa);
        cargarDatosCU02(alejandro);
    }
    
    private void cargarDatosCU02(Cliente alejandro) {
        TipoUnidad refrigerado = tiposUnidad.get(0);
        TipoUnidad torton = tiposUnidad.get(1);
        TipoUnidad cajaSeca = tiposUnidad.get(2);

        // todas las órdenes de prueba salen en 3 días
        LocalDate salida = LocalDate.now().plusDays(3);

        ordenes.add(ordenPrueba("OT-0101", "ORD-0101", "Alejandro Efraín Ibarra Armenta", "Cd. Obregón", "Hermosillo",
                "PC's", torton, salida, 26558.20, "Ruta A", "4.5 Hrs", true));
        ordenes.add(ordenPrueba("OT-0102", "ORD-0102", "Pablo", "Cd. Obregón", "Guasave",
                "Cajas de repuestos", cajaSeca, salida, 31200.00, "Ruta B", "5 Hrs", false));
        ordenes.add(ordenPrueba("OT-0103", "ORD-0103", "Diego", "Cd. Obregón", "Los Mochis",
                "Alimentos", refrigerado, salida, 28450.50, "Ruta A", "3.5 Hrs", true));

        // misma fecha que la salida = DISPONIBLE, antes = NO DISPONIBLE, después = DISPONIBLE EN N DÍAS
        unidades.add(new Unidad("UNI-A1", "Vehículo A1", torton, salida));
        unidades.add(new Unidad("UNI-A2", "Vehículo A2", torton, salida.minusDays(1)));
        unidades.add(new Unidad("UNI-A3", "Vehículo A3", torton, salida.plusDays(2)));
        unidades.add(new Unidad("UNI-B1", "Vehículo B1", torton, salida));
        unidades.add(new Unidad("UNI-B2", "Vehículo B2", torton, salida.plusDays(3)));
  
        unidades.add(new Unidad("UNI-C1", "Vehículo C1", torton, salida.plusDays(2)));
        unidades.add(new Unidad("UNI-C1", "Vehículo C1", cajaSeca, salida));
        unidades.add(new Unidad("UNI-C2", "Vehículo C2", cajaSeca, salida.plusDays(1)));
        unidades.add(new Unidad("UNI-R1", "Vehículo R1", refrigerado, salida));
        unidades.add(new Unidad("UNI-R2", "Vehículo R2", refrigerado, salida.minusDays(1)));
        unidades.add(new Unidad("UNI-R3", "Vehículo R3", refrigerado, salida.plusDays(4)));

        operadores.add(new Operador("OPE-001", "Juan Emilio Valenzuela Felix", "2 Años", 644, salida));
        operadores.add(new Operador("OPE-002", "Enrique Pérez García", "1 Año", 260, salida.minusDays(1)));
        operadores.add(new Operador("OPE-003", "Nicolás Beltrán Salazar", "6 Meses", 0, salida.plusDays(2)));
        operadores.add(new Operador("OPE-004", "Karla María Reyes Arellanes", "3 Años", 1031, salida));
        operadores.add(new Operador("OPE-005", "Luis Antonio García García", "4 Meses", 105, salida.plusDays(3)));
        operadores.add(new Operador("OPE-006", "Víctor Manuel Ortega García", "8 Meses", 218, salida.minusDays(1)));
    }

    private OrdenTransporte ordenPrueba(String id, String folio, String cliente, String origen, String destino, String mercancia,
            TipoUnidad tipo, LocalDate salida, double importe, String ruta, String tiempo, boolean conSeguro) {
        OrdenTransporte o = new OrdenTransporte();
        o.setIdOrdenTransporte(id);
        o.setFolio(folio);
        o.setFechaEmision(LocalDate.now().minusDays(2));
        o.setEstado("CREADA");
        o.setImporteAutorizado(importe);
        o.setCondicionesAcordadas(ruta + " | " + tipo.getNombre() + (conSeguro ? " | Con seguro de carga" : ""));
        o.setFechaSalida(salida);
        o.setTipoUnidad(tipo);
        o.setCliente(cliente);
        o.setOrigen(origen);
        o.setDestino(destino);
        o.setMercancia(mercancia);
        o.setTiempoEstimado(tiempo);
        o.setRuta(ruta);
        o.setServicios(conSeguro
                ? new ArrayList<>(Arrays.asList("Traslado Base", "Maniobra Especial de Carga", "Seguro Adicional de Carga"))
                : new ArrayList<>(Arrays.asList("Traslado Base", "Maniobra Especial de Carga")));
        return o;
    }
}
