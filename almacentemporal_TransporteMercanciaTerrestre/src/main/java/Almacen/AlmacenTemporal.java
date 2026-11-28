package Almacen;
import Entidades.Cliente;
import Entidades.Mercancia;
import Entidades.OrdenTransporte;
import Entidades.PuntoTraslado;
import Entidades.SolicitudTransporte;
import Entidades.TipoUnidad;
import Entidades.Usuario;
import java.time.LocalDate;
import java.util.ArrayList;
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

    private void cargarDatosDePrueba() {
        usuarios.add(new Usuario("USR-001", "Coordinador", "1234"));

        Cliente alejandro = new Cliente("CLI-000001", "Alejandro", "alexibarra123@gmail.com", "XGUA030211VM5", "6442583713");
        clientes.add(alejandro);
        clientes.add(new Cliente("CLI-000002", "Pablo", "pablo@gmail.com", "RKIN120601WN1", "6555555555"));
        clientes.add(new Cliente("CLI-000003", "Diego", "diego@gmail.com", "YGKK710620ZI3", "6555555555"));
        clientes.add(new Cliente("CLI-000004", "Maria", "maria@gmail.com", "CRXK860601OS5", "6555555555"));

        tiposUnidad.add(new TipoUnidad("TU-01", "Camión Refrigerado", 20000, 40, "Refrigerada", "Control de temperatura"));
        tiposUnidad.add(new TipoUnidad("TU-02", "Torton con Cortina", 15000, 35, "Cortina", "Ninguna"));
        tiposUnidad.add(new TipoUnidad("TU-03", "Trailer Caja Seca", 30000, 80, "Seca", "Ninguna"));
        tiposUnidad.add(new TipoUnidad("TU-04", "Camión Plataforma", 25000, 60, "Plataforma", "Maniobras especiales"));
        tiposUnidad.add(new TipoUnidad("TU-05", "Camioneta 3.5 Ton", 3500, 12, "Seca", "Ninguna"));
        tiposUnidad.add(new TipoUnidad("TU-06", "Trailer Refrigerado", 30000, 80, "Refrigerada", "Control de temperatura"));

        SolicitudTransporte previa = new SolicitudTransporte();
        previa.setFolio("SOL-000001");
        previa.setFechaRegistro(LocalDate.now().minusDays(11));
        previa.setCliente(alejandro);
        previa.setFechaCarga(LocalDate.now().minusDays(10));
        previa.setFechaEntrega(LocalDate.now().minusDays(9));
        previa.setEstado("GENERADA (Lista p/ Flota)");
        previa.setOrigen(new PuntoTraslado("PT-1", "Av. Sonora", "100", "Centro", "85000", "Cd. Obregón", "Sonora",
                "", "Alejandro", "6442583713", "08:00 - 12:00"));
        previa.setDestino(new PuntoTraslado("PT-2", "Blvd. Kino", "250", "Pitic", "83150", "Hermosillo", "Sonora",
                "", "Pablo", "6555555555", "09:00 - 14:00"));
        previa.getMercancias().add(new Mercancia("MER-000001", "Pasteles", 20, "Cajas", 1.5, 0.4, 0.4, 0.3, "N/A", "Frágil"));
        solicitudes.add(previa);
    }
    
}
